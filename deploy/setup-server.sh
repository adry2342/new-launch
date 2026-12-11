#!/bin/bash
# Run once on the VPS as root (sudo bash setup-server.sh), from the folder holding
# LaunchServer.jar, config.production.xml, game_blank.xml, imgassets/, launch.service, launch-cmd.
set -e
apt-get update
DEBIAN_FRONTEND=noninteractive apt-get install -y openjdk-17-jre-headless iptables-persistent
id launch >/dev/null 2>&1 || useradd --system --home /opt/launch --shell /usr/sbin/nologin launch
mkdir -p /opt/launch
cp LaunchServer.jar /opt/launch/
[ -f /opt/launch/config.xml ] || cp config.production.xml /opt/launch/config.xml
[ -f /opt/launch/game.xml ]   || cp game_blank.xml /opt/launch/game.xml
cp -r imgassets /opt/launch/
touch /opt/launch/console.in
chown -R launch:launch /opt/launch
install -m 755 launch-cmd /usr/local/bin/launch-cmd
cp launch.service /etc/systemd/system/launch.service
# Oracle Ubuntu images block everything but SSH in iptables: open the game port.
iptables -C INPUT -p tcp --dport 30069 -j ACCEPT 2>/dev/null || iptables -I INPUT -p tcp --dport 30069 -j ACCEPT
netfilter-persistent save
cat > /etc/cron.d/launch-cleanup <<'CRON'
# Keep 30 days of the server's own backups/ snapshots and of its logs (logs include player locations).
17 4 * * * launch find /opt/launch/backups -mindepth 1 -maxdepth 1 -type d -mtime +30 -exec rm -rf {} +
27 4 * * * launch find /opt/launch/logs -type f -mtime +30 -delete
CRON
systemctl daemon-reload
systemctl enable --now launch
sleep 5
systemctl --no-pager status launch | head -15
