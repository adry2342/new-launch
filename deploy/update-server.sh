#!/bin/bash
# From the PC (Git Bash): bash deploy/update-server.sh <ip>   -> builds and uploads a new LaunchServer.jar
set -e
cd "$(dirname "$0")/.."
IP="$1"; KEY="${KEY:-$(ls ../keystore/*.key 2>/dev/null | head -1)}"
[ -n "$IP" ] && [ -f "$KEY" ] || { echo "usage: bash deploy/update-server.sh <ip>   (SSH key: ../keystore/*.key or KEY=...)"; exit 1; }
./gradlew -q :server:jar
scp -i "$KEY" LaunchServer/build/libs/LaunchServer.jar ubuntu@"$IP":/tmp/
ssh -i "$KEY" ubuntu@"$IP" 'sudo systemctl stop launch && sudo cp /tmp/LaunchServer.jar /opt/launch/ && sudo chown launch:launch /opt/launch/LaunchServer.jar && sudo systemctl start launch && sleep 5 && sudo journalctl -u launch -n 15 --no-pager'
