# NEW LAUNCH — Plan para revivir "Launch!"

## 1. Qué hay en el código (resumen del análisis)

El repositorio tiene 5 proyectos (~46.000 líneas de Java):

| Proyecto | Qué es | Estado |
|---|---|---|
| **TobComm** | Protocolo binario propio sobre TCP (mensajes REQUEST / SEND / COMMAND con cabecera de 17 bytes). | Funciona. Java puro. |
| **LaunchGame** | Lógica de juego compartida por cliente y servidor: jugadores, misiles, interceptores, sitios SAM/misiles, minas, alianzas, guerras, economía, radiación, red (sesiones, tareas). | Funciona. Java puro. |
| **LaunchServer** | Servidor de consola: carga `config.xml` (reglas y armas) y `game.xml` (partida), escucha en el puerto TCP 30069, guarda cada cierto tiempo con copias en `backups/`. Tiene ~60 comandos de admin. | **Probado: compila y arranca sin cambios con Java 17.** |
| **LaunchAI** | Un cliente "bot" de escritorio que usa la misma red. | Útil para pruebas automáticas. |
| **LaunchClient** | App Android (MainActivity de 3.300 líneas, ~60 vistas, Google Maps, alertas en segundo plano). | **Roto en Android moderno.** |

Flujo de conexión: el móvil abre TCP → espera tener GPS → envía `Authorise` con un ID de dispositivo de 32 bytes + versión 34 → el servidor busca el usuario → si no existe, pide registro (nombre + avatar) → envía la "foto" completa de la partida → a partir de ahí el móvil manda su ubicación cada 5 s y recibe cambios en tiempo real.

### Por qué no funciona en móviles actuales (causas encontradas)

1. **Pantalla de permisos infinita**: `Utilities.CheckPermissions` exige `WRITE_EXTERNAL_STORAGE` y `READ_PHONE_STATE`; desde Android 11/13 el primero ya no se concede nunca → la app se queda en la pantalla de permisos.
2. **IMEI**: la identidad del jugador sale de `getDeviceId()` (IMEI), prohibido desde Android 10 (lanza excepción).
3. **Google Maps**: la clave API está ligada al paquete y firma del autor original; con nuestra propia firma no se mostrará el mapa.
4. **SafetyNet** (anti-trampas de Google) está cerrado por Google → hay que quitarlo.
5. **Notificaciones** (Android 12+): `PendingIntent` sin `FLAG_IMMUTABLE` → la app se cae; en Android 13+ hace falta pedir permiso de notificaciones.
6. **Herramientas de compilación de 2020**: Gradle 5.6, Android Gradle Plugin 3.6, librerías `android.support` antiguas, `jcenter` (cerrado), WorkManager alfa. No compila hoy.
7. **Servidor del autor** (77.68.17.204) apagado → hace falta un servidor propio.

## 2. Arquitectura objetivo

```
 Móviles amigos (APK firmado por nosotros)  ──TCP 30069──►  Servidor LaunchServer (Java 17)
   Android 7.0 → Android 16                                  game.xml nueva, solo vuestro grupo
```

- **App**: paquete nuevo `com.newlaunch.game` (no choca con la antigua), `minSdk 24` (Android 7), `targetSdk 35`, compilado con SDK 36, AndroidX, AGP 8.x / Gradle 8.14.
- **Identidad**: ID aleatorio seguro generado la primera vez (ya existía en el código como alternativa) + opción de **exportar/importar el ID** para no perder la cuenta al cambiar de móvil.
- **Servidor**: Java 17, partida nueva vacía, tú como admin, script de arranque, copias de seguridad automáticas.
- **Ubicación**: GPS en primer plano (como el original, sin ubicación en segundo plano), con permisos modernos (ubicación precisa/aproximada).
- **Privacidad**: el servidor solo acepta a quien tenga la app; opcionalmente lista blanca de jugadores aprobados.

## 3. Sprints

| Sprint | Objetivo | Validación |
|---|---|---|
| **0. Entorno** | JDK 17 (ya está en tu PC), SDK Android 36 (ya está), instalar `cmdline-tools`, crear emulador, Git local para poder deshacer cualquier cambio. | `adb` ve el emulador. |
| **1. Servidor** | Proyecto Gradle para el servidor (sin NetBeans), partida vacía, config para grupo de amigos, script de arranque, logs. | Arranca, guarda, se reinicia sin perder datos. |
| **2. Compilar la app** | Migración a AGP 8 / AndroidX / dependencias actuales, quitar jcenter y SafetyNet, paquete nuevo, firma propia. | `gradlew assembleRelease` genera APK. |
| **3. Arreglos Android moderno** | Permisos, identidad, notificaciones, PendingIntent, edge-to-edge, receptores `exported`, WorkManager actual, mapa. | App instalada en emulador Android 16: entra, se registra, ve el mapa. |
| **4. Juego de extremo a extremo** | Varios clientes (emulador + bots LaunchAI) en el servidor local: construir, comprar, lanzar, interceptar, alianzas, guerra, notificaciones. | Cada acción comprobada en logs del servidor y en pantalla. |
| **5. Despliegue** | Servidor accesible para tus amigos 24/7 (ver pregunta abajo), APK final, guía de instalación para amigos. | Conexión desde fuera de tu red. |
| **6. Pulido** | Ajustes de equilibrio para un grupo pequeño, textos en español, copia/importación de cuenta, revisión de fallos. | Prueba en tu móvil real. |

## 4. Decisiones que necesito de ti

1. **Dónde vive el servidor** (tiene que estar encendido 24/7, porque los misiles vuelan y la economía avanza aunque nadie juegue).
2. **Mapa**: Google Maps (igual que el original, necesita una clave tuya de Google Cloud) u OpenStreetMap (sin cuentas, pero reescribir toda la parte del mapa).
3. **Prueba en móvil real**: si puedes conectar tu móvil por USB con depuración activada.
