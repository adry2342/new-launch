# Launch! — versión que funciona

Esta es una versión del juego Android **Launch!** que vuelve a funcionar en móviles actuales. Es un juego de estrategia en tiempo real sobre el mapa real, con tu ubicación GPS: construyes bases, compras misiles e interceptores y atacas o te defiendes de otros jugadores.

> **Este juego no es idea mía.** Es una reconstrucción del proyecto original **Launch!**, de *Tobster86* (Fast Apps):
> **https://github.com/Tobster86/launch**
>
> El autor original diseñó y programó todo el juego: reglas, servidor, protocolo de red, app Android, gráficos y textos. Este repositorio parte de su código, tal como estaba en junio de 2021. Lo único que he hecho es:
> - adaptarlo para que vuelva a compilar y a funcionar en Android 7 a 16 y en un servidor propio;
> - corregir algunos fallos;
> - documentarlo.
>
> Todo el mérito del juego es de su autor.

---

## Estado

| Parte | Estado |
|---|---|
| App Android (Android 7 a 16) | Funciona. Versión `35.0-newlaunch`, paquete `com.newlaunch.game` |
| Servidor | Funciona en cualquier máquina con Java 17 o superior (probado en un VPS Linux ARM). Puerto TCP 30069 |
| Mapa | Google Maps. Necesitas tu propia clave |
| Idiomas | Español completo; también inglés, portugués, ruso e indonesio. Los mensajes del servidor se traducen dentro de la app |
| Seguridad | Servidor reforzado: el registro de cuentas nuevas está cerrado por defecto, hay límites contra abusos y comprobaciones en el servidor. Ver [docs/SERVIDOR.md](docs/SERVIDOR.md) |

## Lo que tienes que poner tú

Este repositorio **no incluye** ninguna dirección de servidor, clave ni firma. Para tener tu propia partida necesitas:

| Qué | Dónde va | Para qué |
|---|---|---|
| Tu servidor (`<IP_DEL_SERVIDOR>`) | `../keystore/server.properties` → `SERVER_ADDRESS=<IP_DEL_SERVIDOR>` y `SERVER_PORT=30069` | La app de release se conecta ahí |
| Tu clave de Google Maps | `../keystore/maps.properties` → `MAPS_API_KEY=<TU_CLAVE_DE_MAPS>` | Sin ella, el mapa sale gris |
| Tu llave de firma | `../keystore/<tu-firma>.jks` y `../keystore/keystore.properties` | Firmar el APK y poder actualizarlo encima |
| Tu clave SSH (opcional) | `../keystore/<tu-clave>.key` | Subir el servidor al VPS con `deploy/update-server.sh` |

La carpeta `keystore/` va **al lado** del repositorio, nunca dentro. Los detalles están en [docs/DESARROLLO.md](docs/DESARROLLO.md).

## Documentación

| Documento | Qué contiene |
|---|---|
| [docs/HISTORIA_DEL_PROYECTO.md](docs/HISTORIA_DEL_PROYECTO.md) | Todo lo que se hizo, en orden: por qué no funcionaba, problemas encontrados, cómo se resolvieron y qué se instaló |
| [docs/DESARROLLO.md](docs/DESARROLLO.md) | Estructura del código, cómo compilar el servidor y el APK, ficheros que pones tú y pruebas con bots y emuladores |
| [docs/SERVIDOR.md](docs/SERVIDOR.md) | Cómo montar el servidor, actualizarlo, comandos, copias de seguridad y seguridad |
| [docs/GUIA_ADMIN.md](docs/GUIA_ADMIN.md) | Guía corta del administrador |
| [docs/GUIA_AMIGOS.md](docs/GUIA_AMIGOS.md) | Para jugadores: instalar el APK, permisos, cuenta y lo básico |
| [docs/MANUAL_COMPLETO.md](docs/MANUAL_COMPLETO.md) | Manual completo del juego con iconos |
| [docs/ANALISIS_JUEGO.md](docs/ANALISIS_JUEGO.md) | Análisis de la economía, el equilibrio, la escala, el servidor y la seguridad |
| [CLAUDE.md](CLAUDE.md) | Reglas para asistentes de IA que trabajen en el repositorio |

## Estructura del repositorio

```
TobComm/        Protocolo binario sobre TCP (librería, Java puro)
LaunchGame/     Reglas del juego compartidas por app y servidor (Java puro)
LaunchServer/   Servidor de consola (Gradle :server -> LaunchServer.jar)
LaunchAI/       Bot de pruebas sin pantalla (Gradle :bots -> LaunchBots.jar)
LaunchClient/   App Android (Gradle :app)
deploy/         Configuración de producción, partida vacía, servicio systemd y scripts
docs/           Toda la documentación
tools/          Utilidades de prueba (control del emulador)
```

## Inicio rápido

```bash
# Servidor (JDK 17)
./gradlew :server:jar             # -> LaunchServer/build/libs/LaunchServer.jar
# App (Android SDK 36). La de release necesita ../keystore/ (ver arriba)
./gradlew :app:assembleDebug      # se conecta a 10.0.2.2:30069 (tu PC visto desde el emulador)
./gradlew :app:assembleRelease
# Bots de prueba
./gradlew :bots:jar
```

## Licencia y uso

**Uso experimental y personal, para pruebas. Sin fines comerciales.**

El repositorio original no indica ninguna licencia. Eso significa que el código original sigue siendo de su autor y que yo no puedo darte permisos que él no ha dado. Por eso:

- puedes leerlo, compilarlo y probarlo tú mismo;
- no lo vendas, no lo publiques en tiendas de aplicaciones y no lo presentes como tuyo;
- si el autor original pide que se retire, se retirará.

Lo explica [LICENSE.md](LICENSE.md).

## Créditos

- **Launch!**: juego original de *Tobster86* (Fast Apps): https://github.com/Tobster86/launch
- **Esta versión:** adaptación a Android moderno, servidor propio, correcciones y documentación, por [adry2342](https://github.com/adry2342), con la ayuda de un asistente de IA (Claude, de Anthropic). Diciembre de 2026.
