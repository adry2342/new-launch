# Historia completa del proyecto

Este documento cuenta, en orden, todo lo que se hizo para recuperar **Launch!**: lo que se encontró, los problemas que hubo, cómo se resolvieron, qué se instaló y qué decisiones se tomaron. Sirve para que cualquier persona, o una IA, pueda entender el proyecto sin haber estado presente.

- **Proyecto original:** Launch!, de *Tobster86* (Fast Apps): https://github.com/Tobster86/launch. Último cambio: junio de 2021. No indica licencia.
- **Punto de partida:** el ZIP del repositorio (`launch-main.zip`) y un APK antiguo (`app-release.apk`).
- **Objetivo:** que el juego vuelva a funcionar en móviles Android actuales, con un servidor propio, para jugar en privado con un grupo de amigos. Sin fines comerciales y sin Play Store.
- **Quién lo hizo:** [adry2342](https://github.com/adry2342), con un asistente de IA (Claude, de Anthropic) que hizo el análisis, la programación, las pruebas y el despliegue. Fueron tres sesiones de trabajo, del 11 al 13 de diciembre de 2026.

---

## 1. Qué es el juego y cómo está hecho

Launch! es un juego de estrategia en tiempo real sobre el mapa real. Tu posición GPS es tu posición en el juego. Ganas dinero cada hora, construyes estructuras donde estás físicamente (bases de misiles, bases SAM antiaéreas, torretas centinela y minas) y lanzas misiles contra otros jugadores o sus estructuras. Hay alianzas, guerras semanales entre alianzas, radiación nuclear, mineral para recoger y un sistema anti-trampas.

El código son unas 46.000 líneas de Java en cinco proyectos:

| Proyecto | Qué es |
|---|---|
| **TobComm** | Protocolo binario propio sobre TCP. Hay tres tipos de mensaje (REQUEST, SEND y COMMAND), cada uno con una cabecera de 17 bytes. Cada mensaje recibido se atiende en un hilo nuevo. |
| **LaunchGame** | Reglas del juego, compartidas por la app y el servidor: jugadores, misiles, interceptores, estructuras, alianzas, guerras, economía, radiación, sesiones de red y tareas. |
| **LaunchServer** | Servidor de consola. Lee `config.xml` (reglas, precios y armas) y `game.xml` (la partida), escucha en el puerto TCP 30069, guarda cada cierto tiempo con copia en `backups/` y tiene unos 60 comandos de administración. |
| **LaunchAI** | Un bot de escritorio que el autor dejó a medias y no compilaba. Lo sustituimos por un bot de pruebas propio (`TestBot`). |
| **LaunchClient** | La app Android: `MainActivity` de 3.300 líneas, unas 60 vistas, Google Maps y avisos en segundo plano. |

**Flujo de conexión:**
1. El móvil abre una conexión TCP y espera a tener GPS.
2. Envía `Authorise` con un identificador de dispositivo de 32 bytes y la versión del protocolo (34).
3. El servidor busca la cuenta. Si no existe, la app pide registro (nombre y avatar).
4. El servidor envía la configuración si ha cambiado (lo sabe por una suma de control) y una «foto» completa de la partida.
5. A partir de ahí, el móvil envía su ubicación cada 5 segundos y recibe los cambios en tiempo real.

**Toda la configuración del juego vive en el servidor** (velocidades, alcances, precios, tiempos e iconos). La app la descarga sola al conectarse cuando cambia, así que muchos cambios de reglas no necesitan un APK nuevo.

---

## 2. Por qué no funcionaba en móviles actuales

Esto es lo que se encontró al analizar el código y el APK original:

1. **Pantalla de permisos infinita.** La app exigía `WRITE_EXTERNAL_STORAGE` y `READ_PHONE_STATE`. Desde Android 11 y 13 el primero ya no se concede nunca, así que la app se quedaba para siempre en la pantalla de permisos.
2. **IMEI.** La identidad del jugador salía de `getDeviceId()`, el IMEI. Desde Android 10 esa llamada está prohibida y lanza una excepción.
3. **Google Maps.** La clave estaba ligada al paquete y a la firma del autor, así que con otra firma el mapa sale gris.
4. **SafetyNet.** El anti-trampas de Google que usaba el juego ya no existe.
5. **Notificaciones.** En Android 12 y posteriores, un `PendingIntent` sin `FLAG_IMMUTABLE` cierra la app. En Android 13 y posteriores hay que pedir permiso para notificar.
6. **Herramientas de 2020.** Gradle 5.6, Android Gradle Plugin 3.6, librerías `android.support`, el repositorio `jcenter` (cerrado) y una versión alfa de WorkManager. Hoy no compila.
7. **Servidor del autor apagado** (77.68.17.204). Hacía falta un servidor propio.
8. **Avatares.** Desde Android 10, con el almacenamiento restringido, no se puede leer la ruta de un fichero de la galería.

El servidor, en cambio, **compiló y arrancó sin cambios con Java 17**.

---

## 3. Decisiones del usuario

| Pregunta | Decisión |
|---|---|
| Dónde vive el servidor | En un VPS gratuito (ARM, Linux) que el usuario ya tenía |
| Mapa | Google Maps con una clave del usuario (Maps SDK for Android, sin coste por uso en móvil) |
| Pruebas | Solo con emuladores; no se conecta ningún móvil físico |
| Cambios al juego | «No añadir nada nuevo». Cualquier cambio debe reutilizar la estructura y el estilo existentes, para romper lo mínimo |
| Protección de novato | Se deja como está (12 horas) |
| «Pacificador» | Se deja como está |
| Mejoras sin implementar (vida, botas…) | No se tocan por ahora |
| Botón «rechazar y declarar guerra» | Se quita la parte de declarar guerra |
| Seguridad | Se documenta como resumen con sus defensas, sin recetas de ataque. Después se pidió blindar el servidor |

---

## 4. Entorno de trabajo (PC con Windows 10)

**Qué había y qué se instaló:**
- **Java:** JDK 17 de Eclipse Adoptium, el que descarga Gradle.
  - `JAVA_HOME` debe escribirse con barras de Windows (`C:/Users/...`). Si se escribe al estilo Git Bash (`/c/Users/...`), `gradlew.bat` falla con *«JAVA_HOME is set to an invalid directory»*.
- **Android SDK:** ya estaba instalado (plataforma 36).
  - Se instalaron las `cmdline-tools`, la imagen de sistema de **Android 10** (`system-images/android-29/google_apis`) y la de **Android 16** (`android-36.1/google_apis_playstore`).
- **Emuladores creados:** `NL_Android10` y `NL_Android16`.
- **Git:** este repositorio, y al lado una copia intacta del original.
- **Fuera del repositorio**, en una carpeta `keystore` al lado (nunca se sube):
  - la llave de firma y `keystore.properties`: la firma de la app;
  - `maps.properties`: la clave de Google Maps;
  - `server.properties`: la IP y el puerto que lleva dentro el APK de release;
  - la clave SSH del servidor.

---

## 5. Cronología

### Sesión 1 (11 de diciembre): hacer que funcione

1. **Análisis completo** del código y del APK antiguo. Se escribe `PLAN.md`, con sprints de 0 a 6.
2. **Repositorio.** Se importa el código original sin las partidas guardadas del autor (había datos de jugadores reales), en el commit `ace5440`.
3. **Firma propia.** Se crea el keystore de release. Su huella SHA-1 hace falta para la clave de Maps y para que las actualizaciones se instalen encima de la versión anterior.
4. **Compilación moderna con Gradle**, con un solo proyecto raíz y los módulos `:server`, `:app` y `:bots` (commit `af3ef63`):
   - Gradle 8.14 y Android Gradle Plugin 8.13;
   - compileSdk 36, targetSdk 35 y minSdk 24 (Android 7);
   - todas las importaciones pasadas a AndroidX;
   - SafetyNet eliminado;
   - API nueva de WorkManager;
   - paquete nuevo `com.newlaunch.game`. El namespace Java sigue siendo `com.apps.fast.launch`, para no tocar miles de líneas.
   - Para compilar hubo que añadir `getZIndex()` en la clase de los elementos agrupados del mapa, porque la librería maps-utils nueva lo exige (commit `2f6c114`).
5. **Arreglos de Android moderno** (commit `7a21f9f`):
   - La pantalla de permisos se reescribió: solo la ubicación es obligatoria y las notificaciones son opcionales. Esa era la causa principal del bloqueo.
   - **La identidad ya no usa el IMEI.** Es un identificador aleatorio seguro, generado una sola vez y guardado en el móvil. El código original ya tenía esa alternativa.
   - `PendingIntent` con `FLAG_IMMUTABLE`, permiso de notificaciones en Android 13 y ubicación robusta con ubicación precisa obligatoria.
   - El avatar se lee directamente como imagen, compatible con el almacenamiento restringido.
   - La dirección del servidor se puede configurar según el tipo de compilación. En debug es `10.0.2.2:30069`, que en el emulador es el PC; en release sale de `keystore/server.properties`.
6. **Primera prueba en Android 16.** La app arranca, conecta con un servidor local y registra un jugador. Se arregló el aviso legal, que no dejaba llegar a la casilla de aceptar por falta de margen inferior (commit `8b14cc6`).
7. **Bot de pruebas** `TestBot`, en LaunchAI (commit `83c2b91`). Es un cliente sin pantalla que se registra, reaparece, compra, construye, dispara, crea alianzas y declara guerras, guiado por una lista de pasos. Con él se probó todo el juego.
   - Los misiles tardan en prepararse (un misil básico, unos 8 minutos). Para probar rápido se usó una configuración acelerada en local.
   - **Fallo del original encontrado:** si construías nada más reaparecer, antes de que llegara el GPS, la estructura se creaba en una posición inválida (latitud −5,7·10⁷). Por eso una base SAM «no defendía»: estaba a 3.194 km. Ahora el servidor rechaza construir sin posición válida.
   - Comprobado:
     - combate e impactos;
     - compra de SAM e interceptores;
     - torretas y minas;
     - destrucción de estructuras;
     - interceptación automática. Las bases SAM vienen en modo semiautomático: solo disparan solas si su dueño está desconectado;
     - alianzas, solicitudes, guerra e informes cuando estás desconectado.
8. **Android 10** probado: funciona.
9. **Hallazgo:** con `DebugFlags=1`, que era el valor por defecto, el servidor **nunca guardaba la partida automáticamente**. En producción va a 0.
10. **Guardado al apagar.** El servidor guarda al recibir SIGTERM, y con la entrada de consola cerrada ya no gasta CPU sin parar (commit `f0b118c`).
11. **Fallo del original:** el servidor creaba un lector de consola nuevo en cada vuelta, así que los comandos que llegaban juntos se perdían. Por ejemplo, `save` seguido de `quit`: el `quit` no hacía nada y la partida no se guardaba. Ahora hay un único lector (commit `1d21aba`).
12. **Aviso de ataque con la app cerrada,** probado en Android 10 adelantando el reloj del emulador. WorkManager comprueba como mínimo cada 15 minutos.
13. **Copia de la cuenta.** En Ajustes se puede copiar el código de cuenta, y en la pantalla de registro hay «¿Ya jugabas en otro móvil? Pega tu código de cuenta». Probado borrando los datos de la app: se recupera el mismo jugador con su vida y su dinero (commits `f0b118c` y `0fb6957`).
14. **Textos:**
    - traducción al español completa y revisada (faltaban unos 95 textos y había errores como «¡Lanzamiento!»);
    - textos en inglés sin menciones a IMEI, a la policía británica, a Discord ni a Play Store;
    - ocultos los botones de Discord, Wiki y correo (llevaban a la comunidad antigua) y el de Play Store de la pantalla de actualización obligatoria;
    - moneda por defecto en euros (commits `0fb6957` y `a493573`).
15. **Kit de despliegue** en `deploy/`:
    - configuración de producción adaptada a un grupo pequeño;
    - partida vacía: se quitó la cuenta «Adam Min», que era la del autor;
    - servicio systemd y el comando `launch-cmd`;
    - borrado de copias y registros de más de 30 días;
    - los scripts `setup-server.sh` y `update-server.sh`.
16. **El VPS** ya se usaba para otros servicios, con Docker. **No se ejecutó `setup-server.sh`** porque habría instalado ufw e iptables-persistent y modificado el cortafuegos. Se instaló a mano:
    - en `/opt/launch`, con el usuario `launch` y el servicio `launch`;
    - con el Java 25 que ya tenía el sistema;
    - con una regla de iptables para el puerto 30069, aplicada en vivo y añadida al fichero de reglas, con copia previa.
    - Se comprobó que al reiniciar el servicio se guarda la partida.
17. **El puerto no respondía desde fuera** porque faltaba la regla de entrada TCP 30069 en el cortafuegos web del proveedor (la *Security List* de Oracle Cloud). Eso solo puede hacerlo el dueño de la cuenta en la web. El usuario la añadió.

### Sesión 2 (12 de diciembre): juego real con amigos

1. **Fallo del original, el día del estreno:** la app se cerraba nada más registrarse en una partida vacía. El servidor manda «empieza la foto» y «foto completa», y el cliente podía procesar el segundo antes que el primero. Ahora espera siempre al primero y tiene además una protección (commit `4949a20`).
2. **Clave de Google Maps del usuario**, restringida al paquete `com.newlaunch.game`, a la huella SHA-1 y solo a Maps SDK for Android. Se guarda en `keystore/maps.properties`. El mapa funciona.
3. El usuario se registra (ID 0) y se le hace administrador con `adminify 0`. Sin querer se habían registrado dos jugadores de prueba en el servidor real; se borraron con `obliterate`. **Desde entonces todas las pruebas se hacen en un servidor local, nunca en el real.**
4. **Fallo del original:** al tocar el dinero, la app se cerraba si eras el único jugador. El bonus «Lobo solitario» busca al jugador más cercano y no había ninguno. Se añadió también un selector de idioma en Ajustes, copiando el botón de Tema (commit `5de5978`).
5. **El oro del mapa:** no faltaba nada. Solo lo producen las minas: cada hora sueltan un montón de mineral a menos de 2 km, que cualquiera recoge pasando a menos de 100 m.
6. **Manual completo** del juego con iconos, en `docs/MANUAL_COMPLETO.md` (commit `76e60b5`).
7. Empieza a jugar el primer amigo. Se corrigen fallos que vieron (commit `fba350e`):
   - **Tocar un jugador no hacía nada.** Cada `ClusterManager` de android-maps-utils 3.14 crea su propio `MarkerManager` y, más tarde, en el hilo principal, se pone como receptor de toques del mapa, pisando el de la actividad. Ahora la actividad vuelve a ponerse como receptor después.
   - **Una base SAM en modo manual disparaba sola con su dueño muerto.** Ahora el modo manual no dispara nunca solo; el semiautomático dispara si el dueño está desconectado o muerto.
   - El texto de «Bajas semanales» calculaba mal el siguiente escalón.
   - En las guerras, el mantenimiento de las defensas contaba como gasto de ataque.
   - Se quitó el botón «rechazar y declarar guerra».
   - **Mensajes del servidor traducidos en la app**, con `ServerMessages.java` y `res/values*/server_messages.xml`. El protocolo no cambia: la app reconoce los 114 mensajes en inglés con expresiones regulares y los traduce.
   - versionCode 101.
8. **Versiones.** El servidor compara `MAJOR_VERSION` (34) y `MINOR_VERSION` (0) de `Defs.java`. Si cambia el menor, la app solo avisa; si cambia el mayor, no deja entrar hasta actualizar. Hasta ahora no se ha cambiado, así que los APK antiguos siguen funcionando.
9. **Iconos en vuelo:** los 21 misiles y los 14 interceptores se ven bien con la app recién instalada, y al tocar uno en vuelo se abre su ficha.
10. **Análisis del juego** en `docs/ANALISIS_JUEGO.md`: economía, equilibrio, escala, guerras, código, servidor y seguridad.
    - Corrige algo dicho antes: los puntos por matar o morir siguen en la configuración, pero falta el código que los aplica.
    - Durante esa revisión se empezaron a preparar pruebas de ataque contra un servidor local. Se pararon, el usuario eligió «resumen y cómo defenderse» y no se ejecutó ninguna prueba de ataque.

### Sesión 3 (13 de diciembre): blindaje

1. **Blindaje del servidor** (commit `5b0eb06`). Detalle en [SERVIDOR.md](SERVIDOR.md#seguridad):
   - **Banear solo pueden los administradores.** Antes cualquier jugador con una app modificada podía banear a otros, porque el servidor no comprobaba quién lo pedía.
   - Solo puedes vender tus propias estructuras.
   - El servidor comprueba el alcance del misil y si tiene seguimiento; ya no se fía de la app.
   - Se ignoran los saltos de GPS imposibles: más de 5 km a más de 400 km/h, medidos con la hora del servidor. Antes, un salto enorme hacía que el servidor procesara el camino en pasos de 5 m y podía colgarlo.
   - Límites:
     - mensajes de 512 KB como máximo;
     - 5 avatares por conexión;
     - más de 300 mensajes por segundo cierra la conexión;
     - 6 conexiones por IP y 200 en total.
   - Las acciones de los jugadores se atienden de una en una y nunca a la vez que el turno del juego, así que no se puede gastar dos veces el mismo dinero.
   - El turno del juego captura también `Error`. Antes, un error grave cancelaba el servicio para siempre sin avisar.
   - **El registro de cuentas nuevas está cerrado por defecto.** Se abre con `registration open <minutos>`.
2. **VPS:** se cerró todo lo que no hacía falta y se pusieron límites de conexión en iptables para el puerto 30069 (ver [SERVIDOR.md](SERVIDOR.md#cortafuegos-recomendado)).
3. **Comprobado de nuevo en el emulador:** al tocar tu propio icono se abre tu perfil, y al tocar un misil en vuelo (o en la lista de Avisos) sale su ficha con el tiempo hasta el impacto.
   - Si alguien no lo ve, tiene un APK anterior al versionCode 101.
   - Un misil recién comprado no se puede lanzar hasta que termina de prepararse. Si se intenta antes, el servidor lo rechaza sin dar mensaje.

---

## 6. Problemas encontrados por el camino (resumen)

| Problema | Causa | Solución |
|---|---|---|
| `gradlew` no encuentra Java | `JAVA_HOME` escrito como `/c/...` | Usar `C:/...` |
| El bot original no compila | Código a medio escribir del autor | Bot nuevo `TestBot` |
| Estructuras a miles de km | Construir antes de tener GPS (fallo del original) | El servidor rechaza construir sin posición válida |
| La partida no se guardaba sola | `DebugFlags=1` | 0 en producción |
| `quit` no guardaba | Un lector de consola nuevo en cada vuelta | Un único lector |
| La app se cierra al entrar | Mensajes de la foto procesados fuera de orden | El cliente espera al primero |
| Cierre al tocar el dinero | Lobo solitario sin ningún jugador cerca | Comprobar que no sea nulo |
| Tocar un jugador no hace nada | maps-utils pisa el receptor de toques | La actividad se vuelve a poner como receptor |
| No conecta desde fuera | Falta la regla en el cortafuegos web del proveedor | La añade el dueño de la cuenta en la web |
| `setup-server.sh` peligroso en este VPS | Instalaría ufw e iptables-persistent | Instalación manual |
| MSYS cambia las rutas en Git Bash | `MSYS_NO_PATHCONV` | Desactivarlo al lanzar Python |
| La herramienta que lee la pantalla del emulador devuelve una pantalla vieja con el mapa | Limitación de uiautomator con Google Maps | Usar capturas de pantalla para comprobar |
| El misil del bot «no sale» | El misil aún se estaba preparando | Esperar a que esté listo |

---

## 7. Estado actual

- **App:** versionCode 101 (`35.0-newlaunch`). Funciona en Android 7 a 16.
- **Servidor:** funcionando en un VPS, con el registro cerrado por defecto y copias cada 2 horas.
- **El APK no se publica aquí,** porque lleva dentro la dirección del servidor y la clave de Maps de quien lo compila. Cada uno compila el suyo (ver [DESARROLLO.md](DESARROLLO.md)).
- **Ideas que se descartaron o quedan para más adelante:**
  - un sistema de popularidad, que entre amigos se pactaría;
  - las mejoras sin código (cañón, sabotaje, subterráneo, vida, botas), de las que solo hay imágenes;
  - notificaciones instantáneas, que son mucho trabajo;
  - copia de seguridad diaria fuera del servidor.

---

## 8. Dónde está cada cosa

| Qué | Dónde |
|---|---|
| Código | Este repositorio |
| Original | https://github.com/Tobster86/launch |
| Secretos (firma, Maps, SSH, IP) | Carpeta `keystore` al lado del repositorio, **nunca dentro** |
| Plan inicial y pasos que siguió el usuario | [historico/PLAN.md](historico/PLAN.md) y [historico/PASOS_PARA_TI.md](historico/PASOS_PARA_TI.md) |
| Servidor | `/opt/launch` en el VPS (ver [SERVIDOR.md](SERVIDOR.md)) |
