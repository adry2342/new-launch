#!/bin/bash
# helper: ui.sh dump | tap X Y | shot NAME | text "..." | key CODE
export MSYS_NO_PATHCONV=1
ADB="${ADB:-adb}"
S="${S:-.}"   # carpeta donde se guardan las capturas
D=${DEV:+-s $DEV}
case "$1" in
 dump) $ADB $D shell uiautomator dump /sdcard/u.xml >/dev/null 2>&1; $ADB $D shell cat /sdcard/u.xml | grep -oE '(text|content-desc)="[^"]+"[^>]*bounds="[^"]+"' | sed -E 's/ (resource-id|class|package|checkable|checked|clickable|enabled|focusable|focused|scrollable|long-clickable|password|selected|index|NAF)="[^"]*"//g' ;;
 tap) $ADB $D shell input tap $2 $3 ;;
 shot) $ADB $D exec-out screencap -p > $S/$2.png ;;
 text) $ADB $D shell input text "$2" ;;
 key) $ADB $D shell input keyevent $2 ;;
 *) $ADB $D "$@" ;;
esac
