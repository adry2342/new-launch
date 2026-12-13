# Servidor: cómo se monta y cómo se maneja

En este documento, `<IP_DEL_SERVIDOR>` es la IP pública de tu servidor y `<TU_CLAVE_SSH>` es tu clave SSH. Ninguna de las dos está en el repositorio: pon las tuyas.

## Qué hace falta

- Una máquina Linux con **Java 17 o superior** y el puerto **TCP 30069** abierto. Por ejemplo, un VPS gratuito; se probó en uno ARM con Ubuntu.
- Consume unos 130 MB de RAM y casi nada de CPU.
- **Si el proveedor tiene un cortafuegos en su web** (por ejemplo, la *Security List* de Oracle Cloud), hay que abrir allí también el puerto 30069. Si no, no se puede conectar desde fuera aunque todo lo demás esté bien.

## Instalación

### En una máquina vacía

`deploy/setup-server.sh` lo instala todo:
- Java;
- el usuario y el servicio `launch`;
- el cortafuegos (ufw);
- la limpieza de copias y registros antiguos.

### En una máquina que ya usas para otras cosas

**No ejecutes `setup-server.sh`.** Instala ufw e iptables-persistent, y eso puede romper las reglas de Docker u otros servicios. Haz lo mismo a mano:
1. Crea el usuario `launch`.
2. Copia `LaunchServer.jar`, `deploy/config.production.xml` (como `config.xml`) y `deploy/game_blank.xml` (como `game.xml`) a `/opt/launch`.
3. Instala `deploy/launch.service` y `deploy/launch-cmd`.
4. Abre el puerto 30069 en iptables y añade la regla al fichero de reglas que se cargue al arrancar.

### Dónde queda cada cosa

| Qué | Dónde |
|---|---|
| Servidor | `/opt/launch/LaunchServer.jar` |
| Configuración | `/opt/launch/config.xml` (la producción es `deploy/config.production.xml`) |
| Partida | `/opt/launch/game.xml` |
| Copias automáticas | `/opt/launch/backups/<fecha>/` cada 2 horas. Se borran a los 30 días |
| Iconos de misiles | `/opt/launch/imgassets/<id>.png`. La app los descarga |
| Avatares | `/opt/launch/avatars/` |
| Registros | `/opt/launch/logs/` y `journalctl -u launch` |
| Servicio | `/etc/systemd/system/launch.service`: usuario `launch`, `-Xmx1g`, se reinicia solo |
| Consola | `/opt/launch/console.in`. El comando `sudo launch-cmd <comando>` escribe ahí y muestra la respuesta |

### Comandos habituales

```bash
sudo systemctl status launch
sudo journalctl -u launch -f
sudo systemctl restart launch            # guarda la partida al parar (SIGTERM)
sudo launch-cmd list player
sudo launch-cmd registration open 30     # deja crear cuentas nuevas durante 30 minutos
sudo launch-cmd registration close
sudo launch-cmd adminify <id>
sudo launch-cmd save
sudo launch-cmd help                     # todos los comandos
```

**Comandos que borran o cambian mucho** (úsalos con cuidado):
- `obliterate <id>`: borra un jugador para siempre;
- `purgeavatars`;
- `clean`;
- `banbomb`.

## Actualizar el servidor

1. Compila en el PC: `./gradlew :server:jar`.
2. Comprueba que no hay nadie conectado: `sudo ss -tn state established "( sport = :30069 )"`.
3. Sube el jar y cámbialo, haciendo antes una copia:

```bash
scp -i <TU_CLAVE_SSH> LaunchServer/build/libs/LaunchServer.jar <usuario>@<IP_DEL_SERVIDOR>:/tmp/LaunchServer-new.jar
ssh -i <TU_CLAVE_SSH> <usuario>@<IP_DEL_SERVIDOR> '
  echo save | sudo tee -a /opt/launch/console.in; sleep 4
  d=$(date +%Y%m%d-%H%M)
  sudo cp /opt/launch/LaunchServer.jar /opt/launch/backups/LaunchServer-before-$d.jar
  sudo cp /opt/launch/game.xml /opt/launch/backups/game-before-$d.xml
  sudo systemctl stop launch
  sudo install -o launch -m 644 /tmp/LaunchServer-new.jar /opt/launch/LaunchServer.jar
  sudo systemctl start launch'
```

4. Compruébalo desde fuera con un bot: `java -jar LaunchBots.jar <IP_DEL_SERVIDOR> 30069 Prueba <lat> <lon> status`. Con el registro cerrado, debe contestar «Registro cerrado», y así no crea ninguna cuenta.

`deploy/update-server.sh <IP_DEL_SERVIDOR>` hace lo mismo pero **sin copia de seguridad**.

### Cambiar la configuración

1. Para el servicio.
2. Edita `config.xml`.
3. Arráncalo.

Los móviles descargan solos la configuración nueva al reconectar, porque comparan una suma de control.

## Cortafuegos recomendado

Para el puerto 30069, con iptables:
- rechazar más de 10 conexiones simultáneas desde la misma IP (`connlimit`);
- descartar más de 20 conexiones nuevas por minuto y por IP, con ráfaga de 30 (`hashlimit`);
- aceptar el resto.

Si en la máquina hay Docker, **no uses `netfilter-persistent save`**: guardaría también las reglas que Docker crea en vivo. Edita el fichero de reglas a mano y aplica cada regla también en vivo con `iptables -I`.

Cierra todo lo que no use nadie desde fuera. Por ejemplo, una base de datos debe escuchar solo en `127.0.0.1`. Entra por SSH solo con llave, sin contraseña.

## Seguridad en el código del servidor

| Medida | Detalle |
|---|---|
| Registro cerrado | Solo se crean cuentas mientras el administrador lo tenga abierto (`registration open N`). Si no, la app muestra «Registro cerrado. Pide al administrador que lo abra». Las cuentas que ya existen no se ven afectadas. Al reiniciar el servidor, se vuelve a cerrar |
| Baneos | Solo los administradores |
| Venta de estructuras | Solo las tuyas |
| Lanzamiento | El servidor comprueba el alcance y si el tipo de misil tiene seguimiento |
| GPS | Se ignoran las coordenadas inválidas y los saltos de más de 5 km a más de 400 km/h, medidos con la hora del servidor. El jugador se queda donde estaba hasta que el movimiento sea creíble |
| Tamaño de mensaje | 512 KB como máximo. Si es mayor, se cierra la conexión |
| Avatares | 512 KB como máximo y 5 por conexión |
| Exceso de mensajes | Más de 300 por segundo cierra la conexión |
| Conexiones | 6 por IP y 200 en total |
| Dinero | Las acciones de los jugadores se atienden de una en una y nunca a la vez que el turno del juego |
| Estabilidad | Si el turno del juego lanza un `Error`, se registra y el juego sigue |

Lo rechazado queda en `/opt/launch/logs/cheating/`.

### Lo que no está resuelto

- **La conexión no va cifrada.** La cuenta es un código aleatorio: no lo compartas.
- **El GPS falso solo se detecta en parte.**
  - El servidor avisa a los administradores con mensajes `[Admin]` y bloquea los saltos imposibles.
  - No detecta un GPS falso que se mueva a velocidad normal.

## Problemas típicos

| Síntoma | Qué mirar |
|---|---|
| Nadie puede conectar | `systemctl status launch` y el puerto 30069 en el cortafuegos del proveedor y en iptables |
| Alguien no puede registrarse | El registro está cerrado: `sudo launch-cmd registration open 30` |
| Un jugador se queda «quieto» en el mapa | Hizo un salto de GPS imposible. Se arregla solo con el tiempo. Míralo en `logs/cheating` |
| La app avisa de que hay que actualizar | Ha cambiado `MAJOR_VERSION` o `MINOR_VERSION` en el servidor |
| Hay que recuperar la partida | Para el servicio, copia un `game.xml` de `backups/`, ejecuta `chown launch:launch` sobre él y arranca el servicio |
