# Desarrollo: compilar, probar y modificar

## Requisitos

- **JDK 17.** Si Gradle no lo encuentra, pon `org.gradle.java.home=<ruta del JDK 17>` en `~/.gradle/gradle.properties` (no en el del repositorio).
  - En Git Bash, `JAVA_HOME` tiene que ir con el formato `C:/...`. Si se pone `/c/...`, `gradlew.bat` dice *«JAVA_HOME is set to an invalid directory»*.
- **Android SDK** con la plataforma 36. Para los emuladores, también `cmdline-tools`, `emulator` y las imágenes `android-29;google_apis` (Android 10) y `android-36.1;google_apis_playstore` (Android 16).
- **No hace falta nada más.** Gradle 8.14 se descarga solo con el *wrapper*.

## Módulos de Gradle

| Módulo | Carpeta | Resultado |
|---|---|---|
| `:server` | `LaunchServer/` (incluye `TobComm` y `LaunchGame`) | `LaunchServer/build/libs/LaunchServer.jar` |
| `:bots` | `LaunchAI/` | `LaunchAI/build/libs/LaunchBots.jar` |
| `:app` | `LaunchClient/app/` (comparte las fuentes de `TobComm` y `LaunchGame`) | APK |

```bash
export JAVA_HOME="<ruta del JDK 17>"   # en Git Bash, con el formato C:/...
./gradlew.bat :server:jar
./gradlew.bat :bots:jar
./gradlew.bat :app:assembleDebug     # apunta a 10.0.2.2:30069 (el PC visto desde el emulador)
./gradlew.bat :app:assembleRelease   # firmado; IP y puerto salen de ../keystore/server.properties
```

**Importante:** `LaunchGame` y `TobComm` son el mismo código en la app y en el servidor. Si cambias algo ahí, afecta a los dos. Un cambio que solo toca el servidor no necesita un APK nuevo.

## Ficheros secretos (fuera del repositorio)

`LaunchClient/app/build.gradle` los busca en `../../../keystore/`, es decir, en una carpeta `keystore` **al lado** del repositorio. No están en el repositorio: créalos tú.

| Fichero | Contenido |
|---|---|
| `<tu-firma>.jks` | Llave de firma. Se crea con `keytool -genkeypair`. **Si se pierde, los jugadores tendrían que desinstalar la app para actualizar** |
| `keystore.properties` | `storeFile=<ruta de tu .jks>`, `storePassword=...`, `keyAlias=...`, `keyPassword=...` |
| `maps.properties` | `MAPS_API_KEY=<TU_CLAVE_DE_MAPS>`. Créala en Google Cloud (Maps SDK for Android) y restríngela al paquete `com.newlaunch.game` y a la huella SHA-1 de tu firma |
| `server.properties` | `SERVER_ADDRESS=<IP_DEL_SERVIDOR>` y `SERVER_PORT=30069` para el APK de release |
| `<tu-clave>.key` | Opcional: tu clave SSH del servidor, para `deploy/update-server.sh` |

Para ver la huella SHA-1 de tu firma: `keytool -list -v -keystore <tu-firma>.jks`.

## Versiones

- **App:** `versionCode` y `versionName` en `LaunchClient/app/build.gradle`. Ahora son 101 y `35.0-newlaunch`. Hay que subir el `versionCode` en cada APK nuevo.
- **Protocolo:** `MAJOR_VERSION` (34) y `MINOR_VERSION` (0) en `LaunchGame/src/launch/game/Defs.java`.
  - Si cambia el menor, la app solo avisa.
  - Si cambia el mayor, la app no deja entrar hasta actualizar.
  - Solo hay que cambiarlo si el protocolo deja de ser compatible.

## Probar en local (nunca en el servidor real)

### Servidor local

```bash
mkdir prueba && cd prueba
cp ../LaunchServer/build/libs/LaunchServer.jar .
cp ../deploy/config.production.xml config.xml      # cambia <Port> si quieres otro
cp ../deploy/game_blank.xml game.xml
mkdir logs avatars && cp -r <carpeta imgassets del servidor> imgassets
echo "registration open 120" > cmd.txt            # el registro está cerrado por defecto
tail -f cmd.txt | java -jar LaunchServer.jar      # los comandos se escriben añadiéndolos a cmd.txt
```

`server-run/` está en `.gitignore`: se usa como carpeta local de pruebas.

### Bot de pruebas (`TestBot`)

```bash
java -jar LaunchBots.jar <servidor> <puerto> <nombre> <lat> <lon> <paso> <paso> ...
```

**Pasos disponibles:**
- `respawn`: los jugadores nuevos empiezan muertos y tienen que reaparecer.
- `cms` y `sam`: comprar el sistema de misiles o el antiaéreo que llevas encima.
- `missiles:11,11` e `interceptors:30`: comprar por número de tipo de la config.
- `siteinterceptors:...`
- `buildcms`, `buildsam`, `buildsentry`, `buildore`: construir estructuras.
- `alliance:NOMBRE`, `join`, `accept`, `war`: alianzas y guerras.
- `fireat:NOMBRE`: el nombre exacto del objetivo.
- `wait:SEGUNDOS`, `status` y `stay` (quedarse conectado).

**Cuidado:** un misil recién comprado tarda en prepararse. Si `fireat` se lanza antes, el servidor lo rechaza sin mensaje.

### Emuladores

- AVD `NL_Android10` y `NL_Android16`. Se arrancan con `emulator -avd NL_Android10 -no-snapshot-save`.
- GPS: `adb emu geo fix <lon> <lat>`. Ojo: primero la longitud. Por ejemplo, Madrid es `-3.703 40.417`.
- `tools/ui.sh` hace capturas, toques y escritura por adb: `bash tools/ui.sh shot nombre`, `tap X Y`, `text "..."`, `key 4`.
  - El volcado de pantalla (`dump`) de uiautomator a veces devuelve una pantalla vieja cuando hay un mapa de Google. **Comprueba siempre con capturas.**
- El APK de debug se conecta a `10.0.2.2:30069`. Para el APK de release hay que desinstalar el de debug, porque llevan firmas distintas.

## Dónde está cada cosa en el código

| Tema | Fichero |
|---|---|
| Reglas del servidor (compras, lanzamientos, SAM, guerras…) | `LaunchGame/src/launch/game/LaunchServerGame.java` |
| Movimiento de misiles e interceptores, regla «el interceptor tiene que ser más rápido» | `LaunchGame/src/launch/game/LaunchGame.java` |
| Mensajes de red del servidor | `LaunchGame/src/launch/comm/LaunchServerSession.java` |
| Conexiones entrantes | `LaunchGame/src/launch/comm/LaunchServerComms.java` |
| Formato de los mensajes | `TobComm/src/tobcomm/TobComm.java` |
| Configuración (todos los valores) | `LaunchGame/src/launch/game/Config.java` y el XML `deploy/config.production.xml` |
| Consola de administración | `LaunchServer/src/launchserver/LaunchConsole.java` |
| Carga y guardado de la partida | `LaunchServer/src/storage/XMLGameLoader.java` y `XMLGameSaver.java` |
| App: pantalla principal y mapa | `LaunchClient/app/src/main/java/com/apps/fast/launch/activities/MainActivity.java` |
| App: traducción de mensajes del servidor | `.../components/ServerMessages.java` y `res/values*/server_messages.xml` |
| App: avisos en segundo plano | `.../notifications/LaunchAlertManager.java` y `LaunchAlertWorker.java` |

Los cambios propios llevan un comentario `//New Launch:` para distinguirlos del código original.

## Normas del proyecto

- No añadir funciones nuevas sin que se pidan. Si hay que tocar algo, reutilizar la estructura y el estilo que ya existen.
- Probar siempre en local, con bots o emuladores, y nunca contra el servidor real.
- No subir nunca nada de `keystore/`, ni escribir en el repositorio la IP o las claves de un servidor real.
