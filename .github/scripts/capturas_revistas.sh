#!/usr/bin/env bash
# Prueba la app Revistas UTEQ en el emulador: revistas -> ediciones -> artículos,
# resumen, visor HTML, estado sin conexión y reintento. Guarda capturas en capturas_revistas/.
set -x
D=capturas_revistas
mkdir -p $D
adb install -r revistas/build/outputs/apk/debug/revistas-debug.apk
adb shell am start -W -n ec.edu.uteq.revistas/.RevistasActivity
sleep 20

tocar() {
  adb shell uiautomator dump /sdcard/ui.xml >/dev/null
  adb pull /sdcard/ui.xml /tmp/ui.xml >/dev/null
  python3 - "$@" <<'PY'
import re, sys, subprocess
xml = open('/tmp/ui.xml', encoding='utf-8').read()
for objetivo in sys.argv[1:]:
    for m in re.finditer(r'<node [^>]*>', xml):
        n = m.group(0)
        if f'text="{objetivo}"' in n or f'content-desc="{objetivo}"' in n:
            x1, y1, x2, y2 = map(int, re.search(r'bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"', n).groups())
            subprocess.run(['adb', 'shell', 'input', 'tap', str((x1 + x2) // 2), str((y1 + y2) // 2)])
            sys.exit(0)
print("No encontrado:", sys.argv[1:])
PY
}
captura() { adb exec-out screencap -p > "$D/$1.png"; }
bajar() { adb shell input swipe 540 1700 540 800 400; sleep 3; }
atras() { adb shell input keyevent 4; sleep 3; }

# Pantalla 1: revistas
captura 1_revistas
bajar; captura 1_revistas_2
adb shell input swipe 540 700 540 1800 400; sleep 2

# Pantalla 2: ediciones de la primera revista
tocar "Ver ediciones ›"; sleep 15
captura 2_ediciones
bajar; captura 2_ediciones_2
adb shell input swipe 540 700 540 1800 400; sleep 2

# Pantalla 3: artículos de la primera edición
tocar "Ver artículos científicos ›"; sleep 15
captura 3_articulos
bajar; captura 3_articulos_2

# Resumen (abstract) al tocar la tarjeta
tocar "Toca la tarjeta para leer el resumen"; sleep 3
captura 4_resumen
tocar "Cerrar" "CERRAR"; sleep 2

# Visor HTML
tocar "HTML"; sleep 12
captura 5_html
atras

# Descarga del PDF
tocar "PDF"; sleep 2
captura 6_pdf_descarga
sleep 8
adb shell cmd statusbar expand-notifications; sleep 2
captura 6_pdf_notificacion
adb shell cmd statusbar collapse; sleep 1

# Navegación de regreso: artículos -> ediciones -> revistas
atras; captura 7_regreso_ediciones
atras; captura 7_regreso_revistas

# Manejo de errores: sin conexión y reintento
adb shell svc wifi disable; adb shell svc data disable; sleep 4
adb shell am force-stop ec.edu.uteq.revistas
adb shell am start -W -n ec.edu.uteq.revistas/.RevistasActivity; sleep 10
captura 8_sin_conexion
adb shell svc wifi enable; adb shell svc data enable; sleep 10
tocar "Sin conexión a Internet · Tocar para reintentar" "Tiempo de espera agotado · Tocar para reintentar" "No se pudo consultar el servicio · Tocar para reintentar"
sleep 12
captura 9_reintento_ok

adb logcat -d | grep -iE "revistas|AndroidRuntime|Volley" | tail -200 > $D/logcat.txt || true
ls -la $D
