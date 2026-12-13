# Contexto para asistentes de IA

Este repositorio es una versión de **Launch!**, de Tobster86 (https://github.com/Tobster86/launch), que vuelve a funcionar en Android moderno. El usuario escribe en español: responde en español.

**Lee primero** `docs/HISTORIA_DEL_PROYECTO.md` (qué se hizo y por qué), luego `docs/DESARROLLO.md` (compilar y probar) y `docs/SERVIDOR.md` (servidor).

## Reglas

- **Cambios mínimos.** No añadir funciones que no se hayan pedido. Si hay que tocar algo, reutilizar la estructura y el estilo que ya existen, y marcarlo con `//New Launch:`.
- **Probar en local** con un servidor local, `TestBot` y emuladores. **Nunca contra un servidor real con jugadores.**
- `LaunchGame/` y `TobComm/` son el mismo código en la app y en el servidor. Un cambio solo de servidor no necesita APK; para uno de la app, hay que subir el `versionCode`.
- **Secretos** en `../keystore/`, fuera del repositorio: firma, clave de Maps, dirección del servidor y clave SSH.
  - No subirlos nunca.
  - No escribir en el repositorio ninguna IP, clave ni dato de un servidor real: usar marcadores como `<IP_DEL_SERVIDOR>`.
- **El registro de cuentas nuevas está cerrado por defecto:** `registration open <min>` en la consola del servidor.
- **Seguridad:** documentar defensas, no recetas de ataque. No hacer pruebas de ataque.

## Datos rápidos

- **JDK 17.** Si Gradle no lo encuentra, pon `org.gradle.java.home=<ruta del JDK 17>` en `~/.gradle/gradle.properties`. En Git Bash, `JAVA_HOME` va con el formato `C:/` y no `/c/`.
- **Gradle:** `./gradlew :server:jar`, `:bots:jar` y `:app:assembleRelease`.
- **Servidor:** puerto 30069, `config.xml` y `game.xml`. El despliegue con systemd está en `deploy/`.
