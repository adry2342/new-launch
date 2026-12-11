package com.apps.fast.launch.launchviews;

import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import android.view.View;
import android.widget.TextView;
import com.apps.fast.launch.R;
import com.apps.fast.launch.activities.MainActivity;
import com.apps.fast.launch.components.Utilities;

import launch.game.LaunchClientGame;

/**
 * Permissions screen, rewritten for modern Android (New Launch).
 *
 * The original asked for IMEI (READ_PHONE_STATE) and external storage, which Android 10+/13+ never grant,
 * so the game got stuck here forever. Now only location is mandatory; notifications are optional.
 */
public class PermissionsView extends LaunchView
{
    public PermissionsView(LaunchClientGame game, MainActivity activity)
    {
        super(game, activity);
    }

    @Override
    protected void Setup()
    {
        inflate(context, R.layout.main_permissions, this);

        findViewById(R.id.btnQuit).setOnClickListener(new OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                activity.finish();
            }
        });

        findViewById(R.id.btnEnablePermissions).setOnClickListener(new OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                String[] Permissions = Utilities.GetMissingPermissions(context);

                if(Permissions.length > 0)
                {
                    ActivityCompat.requestPermissions(activity, Permissions, 1);
                }
                else
                {
                    activity.PermissionsMaybeGranted();
                }
            }
        });

        findViewById(R.id.btnAppSettings).setOnClickListener(new OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                //If the user denied twice, Android won't show the dialog again; send them to the app's settings page.
                Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.getPackageName(), null));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        });

        Refresh();
    }

    @Override
    public void Update()
    {
    }

    public void PermissionsUpdated()
    {
        Refresh();
    }

    public void Refresh()
    {
        boolean bLocationGranted = Utilities.LocationPermissionGranted(context);
        boolean bNotificationsGranted = Utilities.NotificationPermissionGranted(context);

        findViewById(R.id.txt_location_granted).setVisibility(bLocationGranted ? VISIBLE : GONE);
        findViewById(R.id.txt_location_not_granted).setVisibility(!bLocationGranted ? VISIBLE : GONE);
        findViewById(R.id.txt_notifications_granted).setVisibility(bNotificationsGranted ? VISIBLE : GONE);
        findViewById(R.id.txt_notifications_not_granted).setVisibility(!bNotificationsGranted ? VISIBLE : GONE);
    }
}
