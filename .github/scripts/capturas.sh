#!/usr/bin/env bash
# Instala el APK en el emulador, abre la app y toma capturas de las 3 pantallas.
set -x
mkdir -p capturas
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell settings put global window_animation_scale 0
adb shell settings put global transition_animation_scale 0
adb shell settings put global animator_duration_scale 0
adb shell am start -W -n ec.edu.uteq.apputeq/.MainActivity
sleep 25

tocar() {
  adb shell uiautomator dump /sdcard/ui.xml >/dev/null
  adb pull /sdcard/ui.xml /tmp/ui.xml >/dev/null
  python3 - "$1" <<'PY'
import re, sys, subprocess
xml = open('/tmp/ui.xml', encoding='utf-8').read()
for m in re.finditer(r'<node [^>]*>', xml):
    n = m.group(0)
    if f'text="{sys.argv[1]}"' in n or f'content-desc="{sys.argv[1]}"' in n:
        x1, y1, x2, y2 = map(int, re.search(r'bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"', n).groups())
        subprocess.run(['adb', 'shell', 'input', 'tap', str((x1 + x2) // 2), str((y1 + y2) // 2)])
        break
PY
}

captura() { adb exec-out screencap -p > "capturas/$1.png"; }
bajar() { adb shell input swipe 540 1700 540 700 400; sleep 3; }

captura noticias
bajar; captura noticias_2

tocar Videos; sleep 20
captura videos
bajar; captura videos_2

tocar Revistas; sleep 20
captura revistas
bajar; captura revistas_2

adb logcat -d | grep -iE "apputeq|AndroidRuntime|supabase" | tail -200 > capturas/logcat.txt || true
ls -la capturas
