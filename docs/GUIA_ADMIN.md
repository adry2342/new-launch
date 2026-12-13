# Guía del administrador

`<IP_DEL_SERVIDOR>` y `<TU_CLAVE_SSH>` son los tuyos; no están en el repositorio.

## Dónde está cada cosa

| Qué | Dónde |
|---|---|
| Código | Este repositorio |
| Claves | `../keystore/`, al lado del repositorio: firma del APK, clave de Maps, dirección del servidor y clave SSH. **Haz copia de seguridad.** Si pierdes la llave de firma, no podrás sacar actualizaciones que se instalen encima |
| Kit de despliegue del servidor | `deploy/` |
| Servidor | `/opt/launch` (servicio `launch` de systemd) |

## Compilar el APK para los jugadores

Necesitas estos ficheros en `../keystore/`:
- `keystore.properties`;
- `maps.properties`, con `MAPS_API_KEY=<TU_CLAVE_DE_MAPS>`;
- `server.properties`, con `SERVER_ADDRESS=<IP_DEL_SERVIDOR>` y `SERVER_PORT=30069`.

```bash
./gradlew :app:assembleRelease
```

El APK sale en `LaunchClient/app/build/outputs/apk/release/app-release.apk`. Para una actualización, sube antes el `versionCode` en `LaunchClient/app/build.gradle`.

## Servidor

Para conectarte: `ssh -i <TU_CLAVE_SSH> <usuario>@<IP_DEL_SERVIDOR>`.

| Acción | Comando (en el servidor) |
|---|---|
| Estado | `sudo systemctl status launch` |
| Ver el registro | `sudo journalctl -u launch -f` |
| Parar, arrancar o reiniciar (guarda la partida al parar) | `sudo systemctl stop launch`, `start` o `restart` |
| Comando de consola | `sudo launch-cmd <comando>` |

### Comandos de consola útiles

| Comando | Qué hace |
|---|---|
| `registration open 60` | **Abre el registro de cuentas nuevas** durante 60 minutos (el número es opcional). Está cerrado por defecto y se vuelve a cerrar solo, también al reiniciar el servidor |
| `registration close` | Cierra el registro ya |
| `registration` | Dice si el registro está abierto |
| `list player` | Lista los jugadores con su ID |
| `idof <texto>` | Busca el ID de un jugador por su nombre |
| `adminify <ID>` y `unadminify <ID>` | Da o quita permisos de administrador. En la app: mantener pulsado sobre un jugador |
| `event <texto>` | Anuncio para todos los jugadores |
| `award <ID> <cantidad> <motivo>` | Regala dinero |
| `rename <ID> <nombre>` | Cambia el nombre de un jugador |
| `tempban <ID> <motivo>`, `permban <ID> <motivo>` y `unban <ID>` | Expulsiones |
| `transfer <ID_origen> <ID_destino>` | Pasa una cuenta a otra |
| `obliterate <ID>` | Borra a un jugador del todo |
| `save` | Guarda la partida. En producción ya se guarda sola y al parar el servicio |

**Para que entre alguien nuevo:**
1. `sudo launch-cmd registration open 30`.
2. Esa persona instala la app y se registra. Su cuenta se queda para siempre aunque el registro se cierre.

Si lo intenta con el registro cerrado, verá «Registro cerrado. Pide al administrador que lo abra». Basta con abrirlo y que vuelva a abrir la app.

**Primer paso después de instalar el servidor:**
1. Regístrate en la app.
2. `sudo launch-cmd list player`.
3. `sudo launch-cmd adminify <tu ID>`.

### Copias de seguridad

- El servidor guarda `game.xml` cada cierto tiempo y hace copias en `/opt/launch/backups/<día>/`. Se borran a los 30 días.
- Para llevarte una copia al PC: `scp -i <TU_CLAVE_SSH> <usuario>@<IP_DEL_SERVIDOR>:/opt/launch/game.xml .`
- **Para restaurar una copia:**
  1. `sudo systemctl stop launch`.
  2. Copia el fichero a `/opt/launch/game.xml`.
  3. `sudo chown launch:launch /opt/launch/game.xml`.
  4. `sudo systemctl start launch`.
- Los registros de `/opt/launch/logs` incluyen ubicaciones de jugadores. Se borran a los 30 días.

### Cambiar las reglas del juego

Edita `/opt/launch/config.xml` y reinicia el servicio. Los valores de `deploy/config.production.xml` están ajustados para un grupo pequeño:

| Ajuste | Original | Ahora |
|---|---|---|
| `NoobProtectionTime` (protección de jugador nuevo; **el código no lo usa**, se aplica la de reaparecer) | 14 días | 2 días |
| `RespawnProtectionTime` (protección al reaparecer) | 48 h | 12 h |
| `RespawnTime` (espera para reaparecer) | 1 h | 30 min |
| `RemoveTime` (borrar jugadores inactivos) | 14 días | 90 días |
| `DebugFlags` | 1 | **0**. Es obligatorio en producción: con 1, la partida no se guarda sola |

Los tiempos van en milisegundos: 1 h = 3600000.

### Actualizar el programa del servidor

Lo explica [SERVIDOR.md](SERVIDOR.md#actualizar-el-servidor).

Si cambias `MAJOR_VERSION` en el código, los móviles con la versión anterior tendrán que instalar el APK nuevo.
