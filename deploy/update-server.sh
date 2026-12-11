#!/bin/bash
# From the PC (Git Bash): bash deploy/update-server.sh <ip>   -> builds and uploads a new LaunchServer.jar
set -e
IP="$1"; KEY="${KEY:-../keystore/oracle_ssh.key}"
cd "$(dirname "$0")/.."
./gradlew -q :server:jar
scp -i "$KEY" LaunchServer/build/libs/LaunchServer.jar ubuntu@"$IP":/tmp/
ssh -i "$KEY" ubuntu@"$IP" 'sudo systemctl stop launch && sudo cp /tmp/LaunchServer.jar /opt/launch/ && sudo chown launch:launch /opt/launch/LaunchServer.jar && sudo systemctl start launch && sleep 5 && sudo journalctl -u launch -n 15 --no-pager'
