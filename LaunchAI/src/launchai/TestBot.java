package launchai;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import launch.comm.clienttasks.Task.TaskMessage;
import launch.game.Config;
import launch.game.GeoCoord;
import launch.game.LaunchClientAppInterface;
import launch.game.LaunchClientGame;
import launch.game.User;
import launch.game.entities.LaunchEntity;
import launch.game.entities.Player;
import launch.game.treaties.Treaty;
import launch.utilities.LaunchClientLocation;
import launch.utilities.LaunchEvent;
import launch.utilities.LaunchLog;
import launch.utilities.LaunchReport;
import launch.utilities.PrivacyZone;
import launch.utilities.Security;

/**
 * New Launch headless test client. Runs the same game/protocol code as the Android app, with a scripted list of actions.
 *
 * Usage: java -jar LaunchBots.jar <server> <port> <name> <lat> <lon> <step> [step...]
 * Steps: respawn | cms | sam | missiles:TYPE,TYPE | interceptors:TYPE | buildcms | buildsam | buildsentry | buildore
 *        alliance:NAME | fireat:PLAYERNAME | wait:SECONDS | status | stay
 */
public class TestBot implements LaunchClientAppInterface
{
    private static final String LOG = "Bot";

    private final LaunchClientGame game;
    private final String strName;
    private final double dblLat, dblLon;
    private final Queue<String> Steps = new LinkedList<>();

    private volatile boolean bAuthenticated = false;
    private volatile boolean bBusy = false;
    private volatile long oWaitUntil = 0;
    private volatile boolean bStay = false;
    private volatile int lSucceeded = 0, lFailed = 0;
    private String strCurrentStep = "";

    public static void main(String[] args) throws Exception
    {
        if(args.length < 5)
        {
            System.out.println("Usage: <server> <port> <name> <lat> <lon> <step> [step...]");
            return;
        }

        List<String> Steps = new ArrayList<>();
        for(int i = 5; i < args.length; i++)
            Steps.add(args[i]);

        new TestBot(args[0], Integer.parseInt(args[1]), args[2], Double.parseDouble(args[3]), Double.parseDouble(args[4]), Steps);
    }

    public TestBot(String strServer, int lPort, String strName, double dblLat, double dblLon, List<String> Steps) throws Exception
    {
        this.strName = strName;
        this.dblLat = dblLat;
        this.dblLon = dblLon;
        this.Steps.addAll(Steps);

        LaunchLog.SetConsoleLoggingEnabled(LaunchLog.LogType.APPLICATION, true);
        LaunchLog.SetConsoleLoggingEnabled(LaunchLog.LogType.TASKS, true);

        game = new LaunchClientGame(null, this, new ArrayList<PrivacyZone>(), strServer, lPort);

        //Stable identity per bot name, so a bot keeps its account across runs.
        byte[] cDeviceID = Security.GetSHA256(("newlaunch-testbot-" + strName).getBytes(StandardCharsets.UTF_8));
        game.SetDeviceID(cDeviceID, "TestBot|" + strName, "/data/user/0/com.newlaunch.game");
        game.Resume();

        Log("Started. Connecting to " + strServer + ":" + lPort);
    }

    private void Log(String s) { System.out.println("[BOT " + strName + "] " + s); }

    private void NextStep()
    {
        Player us = game.GetOurPlayer();

        if(Steps.isEmpty())
        {
            if(!bStay)
            {
                Log(String.format("DONE. succeeded=%d failed=%d", lSucceeded, lFailed));
                game.Suspend();
                System.exit(lFailed == 0 ? 0 : 1);
            }
            return;
        }

        strCurrentStep = Steps.poll();
        String[] parts = strCurrentStep.split(":", 2);
        String cmd = parts[0];
        String arg = parts.length > 1 ? parts[1] : "";
        Log("STEP " + strCurrentStep);

        switch(cmd)
        {
            case "respawn":
                if(us.Destroyed()) { bBusy = true; game.Respawn(); }
                else Log("  already alive");
                break;
            case "cms": bBusy = true; game.PurchaseMissileSystem(); break;
            case "sam": bBusy = true; game.PurchaseSAMSystem(); break;
            case "missiles": bBusy = true; game.PurchaseMissilesPlayer((byte)0, ParseTypes(arg)); break;
            case "interceptors": bBusy = true; game.PurchaseInterceptorsPlayer((byte)0, ParseTypes(arg)); break;
            case "siteinterceptors":
            {
                int lSite = -1;
                for(launch.game.entities.Structure st : game.GetOurStructures())
                    if(st instanceof launch.game.entities.SAMSite && !st.Destroyed()) lSite = st.GetID();
                if(lSite < 0) { Log("  FAIL no SAM site"); lFailed++; break; }
                bBusy = true;
                game.PurchaseInterceptors(lSite, (byte)0, ParseTypes(arg));
            }
            break;
            case "join":
            case "war":
            {
                launch.game.Alliance found = null;
                for(launch.game.Alliance a : game.GetAlliances())
                    if(a.GetName().equalsIgnoreCase(arg)) found = a;
                if(found == null) { Log("  FAIL no alliance " + arg); lFailed++; break; }
                bBusy = true;
                if(cmd.equals("join")) game.JoinAlliance(found.GetID()); else game.DeclareWar(found.GetID());
            }
            break;
            case "accept":
            {
                Player p = null;
                for(Player x : game.GetPlayers()) if(x.GetName().equalsIgnoreCase(arg)) p = x;
                if(p == null) { Log("  FAIL no player " + arg); lFailed++; break; }
                bBusy = true;
                game.AcceptJoin(p.GetID());
            }
            break;
            case "alliances":
                for(launch.game.Alliance a : game.GetAlliances())
                    Log("  ALLIANCE " + a.GetID() + " " + a.GetName());
                Log("  our alliance id=" + us.GetAllianceMemberID() + " joining=" + us.GetAllianceJoiningID() + " wars=" + game.GetTreaties().size());
                break;
            case "buildcms": bBusy = true; game.ConstructMissileSite(false); break;
            case "buildsam": bBusy = true; game.ConstructSAMSite(); break;
            case "buildsentry": bBusy = true; game.ConstructSentryGun(); break;
            case "buildore": bBusy = true; game.ConstructOreMine(); break;
            case "alliance": bBusy = true; game.CreateAlliance(arg, "Test alliance", 0); break;
            case "fireat":
            {
                Player target = null;
                for(Player p : game.GetPlayers())
                    if(p.GetName().equalsIgnoreCase(arg)) target = p;

                if(target == null) { Log("  FAIL no player named " + arg); lFailed++; break; }
                if(us.GetMissileSystem() == null) { Log("  FAIL we have no missile system"); lFailed++; break; }

                byte cSlot = -1;
                for(byte s = 0; s < us.GetMissileSystem().GetSlotCount(); s++)
                    if(us.GetMissileSystem().GetSlotReadyToFire(s)) { cSlot = s; break; }

                if(cSlot < 0) { Log("  no missile ready yet, retrying in 5s"); ((LinkedList<String>)Steps).addFirst(strCurrentStep); oWaitUntil = System.currentTimeMillis() + 5000; break; }

                Log(String.format("  launching slot %d at %s (%.4f,%.4f)", cSlot, target.GetName(), target.GetPosition().GetLatitude(), target.GetPosition().GetLongitude()));
                bBusy = true;
                game.LaunchMissilePlayer(cSlot, false, target.GetPosition(), target.GetID());
            }
            break;
            case "wait": oWaitUntil = System.currentTimeMillis() + Long.parseLong(arg) * 1000L; break;
            case "status": Status(); break;
            case "stay": bStay = true; break;
            default: Log("  unknown step"); lFailed++;
        }
    }

    private void Status()
    {
        Player us = game.GetOurPlayer();
        Log(String.format("  STATUS id=%d hp=%d/%d wealth=%d cms=%s sam=%s players=%d missilesInFlight=%d",
                us.GetID(), us.GetHP(), us.GetMaxHP(), us.GetWealth(),
                us.GetHasCruiseMissileSystem(), us.GetHasAirDefenceSystem(), game.GetPlayers().size(), game.GetMissiles().size()));
    }

    private static byte[] ParseTypes(String s)
    {
        String[] t = s.split(",");
        byte[] r = new byte[t.length];
        for(int i = 0; i < t.length; i++) r[i] = (byte)Integer.parseInt(t[i].trim());
        return r;
    }

    //--- LaunchClientAppInterface ---

    @Override
    public void GameTicked(int lMS)
    {
        if(!bAuthenticated || bBusy || game.GetOurPlayer() == null || !game.GetInteractionReady())
            return;

        if(System.currentTimeMillis() < oWaitUntil)
            return;

        NextStep();
    }

    @Override public void SaveConfig(Config config) { }
    @Override public void SaveAvatar(int lAvatarID, byte[] cData) { }
    @Override public void AvatarUploaded(int lAvatarID) { }
    @Override public void SaveImage(int lImageID, byte[] cData) { }
    @Override public boolean PlayerLocationAvailable() { return true; }
    @Override public LaunchClientLocation GetPlayerLocation() { return new LaunchClientLocation(dblLat, dblLon, 5.0f, "GPS"); }
    @Override public void EntityUpdated(LaunchEntity entity) { }
    @Override public void EntityRemoved(LaunchEntity entity) { }
    @Override public void TreatyUpdated(Treaty treaty) { }
    @Override public void MajorChanges() { }

    @Override
    public void Authenticated()
    {
        Log("Authenticated.");
        bAuthenticated = true;
    }

    @Override
    public void AccountUnregistered()
    {
        Log("Not registered. Registering as " + strName);
        game.Register(strName, 0);
    }

    @Override public void AccountNameTaken() { Log("FAIL name taken"); System.exit(2); }
    @Override public void MajorVersionMismatch() { Log("FAIL major version mismatch"); System.exit(3); }
    @Override public void MinorVersionMismatch() { }

    @Override
    public void ActionSucceeded()
    {
        Log("  OK " + strCurrentStep);
        lSucceeded++;
    }

    @Override
    public void ActionFailed()
    {
        Log("  FAILED " + strCurrentStep);
        lFailed++;
    }

    @Override public void ShowTaskMessage(TaskMessage message) { }
    @Override
    public void DismissTaskMessage()
    {
        //Tasks signal completion this way. Give the server a moment to push the resulting state, then continue.
        if(bBusy)
        {
            Log("  done " + strCurrentStep);
            oWaitUntil = System.currentTimeMillis() + 1500;
            bBusy = false;
        }
    }
    @Override public void NewEvent(LaunchEvent event) { Log("EVENT " + event.GetMessage()); }
    @Override public void NewReport(LaunchReport report) { Log("REPORT " + report.GetMessage()); }
    @Override public void Quit() { }
    @Override public void AllianceCreated() { }
    @Override public String GetProcessNames() { return ""; }
    @Override public boolean GetConnectionMobile() { return false; }
    @Override public void DeviceChecksRequested() { game.DeviceCheck(false, false, 0, true, true); }
    @Override public void DisplayGeneralError() { Log("General error"); }
    @Override public void TempBanned(String strReason, long oDuration) { Log("FAIL banned " + strReason); System.exit(4); }
    @Override public void PermBanned(String strReason) { Log("FAIL perm banned " + strReason); System.exit(4); }
    @Override public void ReceiveUser(User user) { }
}
