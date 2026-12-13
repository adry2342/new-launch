# Launch! (New Launch) – Manual completo del juego

Todas las mecánicas, estructuras, misiles, pantallas e iconos del juego. Las cifras salen del **código** y de la **configuración real de tu servidor**, comprobadas el 12/12/2026. Si cambias `config.xml` en el servidor, cambiarán los números; el funcionamiento seguirá igual.

**Índice**

1. [Lo esencial en un minuto](#1-lo-esencial-en-un-minuto)
2. [La pantalla principal](#2-la-pantalla-principal)
3. [El mapa: colores, marcadores y círculos](#3-el-mapa-colores-marcadores-y-círculos)
4. [Tu jugador: vida, muerte y protección](#4-tu-jugador-vida-muerte-y-protección)
5. [Dinero](#5-dinero)
6. [Estructuras: reglas comunes](#6-estructuras-reglas-comunes)
7. [Cada estructura en detalle](#7-cada-estructura-en-detalle)
8. [Sistemas que llevas encima](#8-sistemas-que-llevas-encima)
9. [Mejoras, recarga y preparación](#9-mejoras-recarga-y-preparación)
10. [Todos los misiles](#10-todos-los-misiles)
11. [Cómo atacar, paso a paso](#11-cómo-atacar-paso-a-paso)
12. [Daño de las explosiones](#12-daño-de-las-explosiones)
13. [Armas nucleares: radiación y pulso electromagnético](#13-armas-nucleares-radiación-y-pulso-electromagnético)
14. [Todos los interceptores](#14-todos-los-interceptores)
15. [Cómo funciona la intercepción](#15-cómo-funciona-la-intercepción)
16. [Botín: mineral y escombros](#16-botín-mineral-y-escombros)
17. [Alianzas](#17-alianzas)
18. [Guerras y afiliaciones](#18-guerras-y-afiliaciones)
19. [Todas las pantallas](#19-todas-las-pantallas)
20. [Ajustes y perfil](#20-ajustes-y-perfil)
21. [Avisos y notificaciones](#21-avisos-y-notificaciones)
22. [Ubicación y zonas de privacidad](#22-ubicación-y-zonas-de-privacidad)
23. [Inactividad, cierre de cuenta y expulsiones](#23-inactividad-cierre-de-cuenta-y-expulsiones)
24. [Opciones de administrador](#24-opciones-de-administrador)
25. [Calendario: qué pasa y cuándo](#25-calendario-qué-pasa-y-cuándo)
26. [Rarezas del juego que conviene saber](#26-rarezas-del-juego-que-conviene-saber)
27. [Chuleta de números](#27-chuleta-de-números)

---

## 1. Lo esencial en un minuto

- Juegas en el **mundo real**: tu muñeco está donde está tu móvil. Para construir, recoger botín o reparar gratis tienes que **ir al sitio**.
- Empiezas con **10.000 €** y ganas dinero cada hora.
- Construyes **bases de misiles** para atacar, **bases SAM** y **torretas** para defenderte, y **minas** para generar mineral.
- Los misiles vuelan en tiempo real por el mapa. El atacado tiene ese tiempo para interceptarlos.
- Mueres si te quedas a 0 de vida. Reapareces a los 30 minutos con 12 horas de protección.
- Cada **lunes** se ponen a cero las estadísticas y terminan las guerras y afiliaciones.

> **Lo más importante entre amigos:** quien no está en tu alianza es «neutral», y las torretas **disparan a los neutrales**. Si no queréis mataros al pasar cerca, meteos en la misma alianza.

---

## 2. La pantalla principal

### Barra de arriba

| Icono | Qué es | Al tocarlo |
|---|---|---|
| (€ 10000) | Tu dinero | Abre **Riqueza**: ingresos, bonificaciones y costes |
| (200/200PV) | Tu vida. Verde = completa, amarillo = más de la mitad, rojo = la mitad o menos. Debajo, el tiempo hasta curarte del todo o, si hay radiación, hasta morir | Ofrece curarte pagando |
| ![button_location](manual_iconos/button_location.png) | Precisión del GPS en metros. Verde = posición de hace menos de 10 s; amarillo = de 10 a 20 s; rojo = vieja o peor de 250 m; azul = estás en una zona de privacidad | Centra el mapa en ti. **Mantener pulsado** abre la pantalla Ubicación |
| ![button_signal](manual_iconos/button_signal.png) | Conexión con el servidor. Verde con «ms» = conectado. Rojo = descargando datos o cuenta atrás para reconectar | Igual que el anterior |
| ![button_map_tools_show](manual_iconos/button_map_tools_show.png) / ![button_map_tools_hide](manual_iconos/button_map_tools_hide.png) | Mostrar u ocultar las herramientas del mapa | Abre o cierra la columna de filtros |

En el centro pueden aparecer:

| Icono | Qué es |
|---|---|
| ![button_respawn](manual_iconos/button_respawn.png) | **Reaparecer**. Solo sale si estás muerto y ya ha pasado el tiempo de espera |
| ![radiation_trefoil](manual_iconos/radiation_trefoil.png) | Estás en una zona radiactiva |
| Texto amarillo | Los 3 últimos sucesos del servidor (lanzamientos, muertes, construcciones…). Se ven 30 segundos |

### Botones de abajo

| Icono | Nombre | Para qué sirve |
|---|---|---|
| ![button_build](manual_iconos/button_build.png) | Construir | Construir una estructura donde estás |
| ![button_missiles](manual_iconos/button_missiles.png) | Tus misiles | El lanzador de misiles que llevas encima |
| ![button_interceptors](manual_iconos/button_interceptors.png) | Tus interceptores | La defensa aérea que llevas encima |
| ![button_diplomacy](manual_iconos/button_diplomacy.png) | Alianzas | Crear, buscar o gestionar alianzas. **Parpadea en rojo** si eres líder y hay peticiones pendientes |
| ![button_reports](manual_iconos/button_reports.png) | Informes | Historial de lo que te ha pasado. **Amarillo** = informe normal; **rojo** = informe importante |
| ![button_threats](manual_iconos/button_threats.png) | Avisos | Misiles que van hacia ti y problemas. **Rojo** = te están atacando; **amarillo** = hay algún problema |
| ![button_players](manual_iconos/button_players.png) | Jugadores | Clasificación de todos los jugadores |
| ![button_settings](manual_iconos/button_settings.png) | Ajustes | Configuración, perfil y cuenta |

### Herramientas del mapa

Un filtro apagado se ve oscurecido. Los filtros solo cambian lo que ves tú.

| Icono | Qué hace |
|---|---|
| ![view_select](manual_iconos/view_select.png) | Pasa al modo **selección**: arrastra el dedo para dibujar un rectángulo y ver todo lo que hay dentro. Tus estructuras salen agrupadas por tipo, para encenderlas, apagarlas o cambiar el modo SAM de golpe |
| ![view_zoom](manual_iconos/view_zoom.png) | Vuelve al modo normal de mover el mapa y hacer zoom |
| ![view_neutral](manual_iconos/view_neutral.png) | Mostrar u ocultar lo de jugadores neutrales |
| ![icon_affiliate](manual_iconos/icon_affiliate.png) | Mostrar u ocultar lo de los amigos |
| ![icon_war](manual_iconos/icon_war.png) | Mostrar u ocultar lo de los enemigos |
| ![view_players](manual_iconos/view_players.png) | Jugadores |
| ![view_missile_sites](manual_iconos/view_missile_sites.png) | Bases de misiles |
| ![view_sam_sites](manual_iconos/view_sam_sites.png) | Bases SAM |
| ![view_missiles](manual_iconos/view_missiles.png) | Misiles en vuelo |
| ![view_interceptors](manual_iconos/view_interceptors.png) | Interceptores en vuelo |
| ![view_sentry_guns](manual_iconos/view_sentry_guns.png) | Torretas centinela |
| ![view_ore_mines](manual_iconos/view_ore_mines.png) | Minas |
| ![view_loots](manual_iconos/view_loots.png) | Botín |
| ![view_map](manual_iconos/view_map.png) / ![view_satellite](manual_iconos/view_satellite.png) | Vista actual, mapa o satélite. Tócalo para cambiar a la otra |

---

## 3. El mapa: colores, marcadores y círculos

### Colores: de quién es cada cosa

| Color | Significado |
|---|---|
| **Verde** | Tuyo |
| **Cian** | De un aliado (tu misma alianza) |
| **Azul** | De un afiliado (alianza amiga) |
| **Rojo** | De un enemigo (alianza en guerra con la tuya) |
| **Blanco** | Neutral |
| **Magenta** | Petición pendiente (quiere unirse a tu alianza, o hay una afiliación propuesta) |

### Marcadores

| Icono | Qué es |
|---|---|
| ![marker_player](manual_iconos/marker_player.png) | Jugador sin avatar. Con avatar se ve su foto, con un aro del color de la relación |
| ![marker_player_dead](manual_iconos/marker_player_dead.png) | Jugador muerto |
| ![marker_missilesite](manual_iconos/marker_missilesite.png) | Base de misiles |
| ![marker_missilesitenuke](manual_iconos/marker_missilesitenuke.png) | Base de misiles **nuclear** |
| ![marker_samsite](manual_iconos/marker_samsite.png) | Base SAM |
| ![marker_sentry](manual_iconos/marker_sentry.png) | Torreta centinela |
| ![marker_oremine](manual_iconos/marker_oremine.png) | Mina de mineral |
| ![marker_loot](manual_iconos/marker_loot.png) | Botín (mineral o escombros) |
| ![marker_missile](manual_iconos/marker_missile.png) | Misil en vuelo. Algunos tipos tienen dibujo propio |
| ![marker_missilenuke](manual_iconos/marker_missilenuke.png) | Misil nuclear en vuelo |
| ![marker_interceptor](manual_iconos/marker_interceptor.png) | Interceptor en vuelo |
| ![marker_ecm](manual_iconos/marker_ecm.png) | Aro alrededor de un misil: lleva contramedidas (ECM) |
| ![cluster_loot](manual_iconos/cluster_loot.png) ![cluster_missilesite](manual_iconos/cluster_missilesite.png) ![cluster_samsite](manual_iconos/cluster_samsite.png) ![cluster_sentrygun](manual_iconos/cluster_sentrygun.png) ![cluster_oremine](manual_iconos/cluster_oremine.png) | Grupos: varios iconos del mismo tipo muy juntos. Acércate para separarlos |
| ![marker_texas_obelisk](manual_iconos/marker_texas_obelisk.png) | Homenaje a Dotncarry (1979-2019), un jugador del Launch! original. Está en Texas y no hace nada en la partida |

Cada estructura lleva además un **puntito** con su estado:

| Punto | Estado |
|---|---|
| ![overlay_online](manual_iconos/overlay_online.png) Verde | Activa |
| ![overlay_booting](manual_iconos/overlay_booting.png) Naranja | Arrancando |
| ![overlay_offline](manual_iconos/overlay_offline.png) Rojo | Apagada |
| ![overlay_selling](manual_iconos/overlay_selling.png) Negro | Desmantelándose |

Un jugador o estructura **semitransparente** está protegido y no se le puede dañar.

### Líneas y círculos

| Dibujo | Significado |
|---|---|
| Línea roja | Trayectoria de un misil normal |
| Línea naranja | Trayectoria de un misil que **persigue** a un jugador |
| Línea azul | Trayectoria de un interceptor |
| Círculo relleno en el destino de un misil | Zona de explosión |
| Círculo mayor en el destino de un misil nuclear | Alcance del pulso electromagnético |
| Círculo relleno grande permanente | Zona radiactiva |
| Anillos rojos al tocar una base de misiles | Alcance de los misiles que tiene. Más grueso = más unidades de ese tipo |
| Anillos azules al tocar una base SAM | Alcance de los interceptores que tiene |
| Anillo azul al tocar una torreta | Su alcance (1 km) |
| Círculo amarillo y anillo rojo al tocar una mina | Zona donde suelta mineral (2 km) y zona de competencia con otras minas (4 km) |
| Anillo gris fino al tocar una estructura | Los 100 m donde no se puede construir otra |
| Círculo gris al tocar una estructura dañada | Zona a la que acercarse para repararla gratis (100 m) |
| Círculo verde al tocar un botín | Zona de recogida (100 m) |

### Qué no se ve a simple vista

- Las **estructuras de jugadores neutrales y afiliados están ocultas por defecto**. Para verlas, toca al jugador y pulsa ![button_show](manual_iconos/button_show.png) (Mostrar). Se ocultan con ![button_hide](manual_iconos/button_hide.png). Las tuyas, las de aliados y las de enemigos se ven siempre.
- El **botín** solo aparece si está a menos de 100 km de ti.

### Tocar el mapa

- **Tocar un sitio vacío** muestra las coordenadas, si es radiactivo y hasta cuándo, las 3 cosas más cercanas y el botón ![button_missile_target](manual_iconos/button_missile_target.png) para atacar ese punto.
- **Tocar un marcador** abre su ficha. Todas tienen estos botones:

| Icono | Qué hace |
|---|---|
| ![button_location](manual_iconos/button_location.png) | Centrar el mapa en esa cosa |
| ![button_zoom](manual_iconos/button_zoom.png) | Centrar y acercar |
| ![button_expand](manual_iconos/button_expand.png) / ![button_contract](manual_iconos/button_contract.png) | Agrandar o encoger la ficha |
| ![button_close](manual_iconos/button_close.png) | Cerrar la ficha |

---

## 4. Tu jugador: vida, muerte y protección

### Vida

| Dato | Valor |
|---|---|
| Vida máxima | 200 PV |
| Curación natural | 1 PV cada 15 minutos (de 0 a 200 serían 50 horas) |
| Curación pagando | 15 € por PV, inmediata y total. Se hace tocando tu vida en la barra de arriba |
| Radiación | −1 PV cada 6 minutos (de 200 a 0 en 20 horas). En zona radiactiva no te curas solo |

### Cómo se muere

- Por la explosión de un misil.
- Por una torreta centinela: si acierta, es **muerte instantánea**.
- Por radiación.
- Por estar 7 días sin abrir la app, o por cerrar la cuenta.

### Qué pierdes y qué conservas al morir

| Pierdes | Conservas |
|---|---|
| El lanzador y la defensa aérea que llevas encima, con todo lo cargado (sin devolución) | Tu dinero |
| El ingreso básico (350 €/h) mientras sigas muerto | Todas tus estructuras, que siguen funcionando |
| La bonificación de Superviviente hasta el lunes | Las demás bonificaciones |

Muerto no puedes construir, comprar, vender, lanzar, encender ni apagar nada. Tampoco se mueve tu posición ni recoges botín.

### Reaparecer

1. Esperas **30 minutos** (24 horas en el caso del [abandono bajo ataque](#23-inactividad-cierre-de-cuenta-y-expulsiones)).
2. Pulsas ![button_respawn](manual_iconos/button_respawn.png). No es automático.
3. Vuelves con 200 PV, sin dinero extra y con **12 horas de protección**.

Los jugadores nuevos empiezan «muertos», pero pueden reaparecer al instante.

### Protección tras reaparecer (12 horas)

**Lo que te da:** ni las explosiones, ni las torretas, ni la radiación te hacen daño. Las estructuras que **construyas mientras estás protegido** también son invulnerables a las explosiones.

**Lo que no cubre:** las estructuras que ya tenías antes de morir **no** quedan protegidas. El pulso electromagnético sí puede reiniciar las protegidas.

**La pierdes antes de tiempo, junto con la de tus estructuras, si:**
- lanzas un misil;
- lanzas un interceptor **a mano** (los automáticos de una base SAM no cuentan);
- construyes una base nuclear, mejoras una base a nuclear o compras un misil nuclear.

Con la protección activa tampoco puedes **crear** una alianza, aunque sí unirte a una.

---

## 5. Dinero

- Dinero inicial: **10.000 €**.
- El ingreso se cobra **una vez por hora, al cambiar la hora en punto**.
- **Límite: 40.000 €.** Al llegar dejas de recibir el ingreso por hora. El botín, las ventas y los premios sí suman por encima del límite.

### Ingresos por hora (pantalla Riqueza)

Verde = la estás cobrando. Rojo = no la cobras. Toca cada una para ver la explicación.

| Bonificación | €/hora | Condición exacta |
|---|---:|---|
| Ingreso básico | 350 | Estar vivo |
| Presencia diplomática | 50 | Tener avatar |
| Compromiso político | 25 | Estar en una alianza que tenga avatar |
| Defensor de la nación | 50 | Tener al menos una base SAM o torreta **activa** |
| Superpotencia nuclear | 25 | Tener una base de misiles nuclear, aunque esté apagada |
| Bajas semanales | 10 por nivel | Según tus bajas de la semana: 1 baja = 10 €, 2 = 20 €, 4 = 30 €, 8 = 40 €, 16 = 50 €… |
| Superviviente | 10 | No haber muerto esta semana |
| Hippie | 5 | No haber tenido gasto ofensivo esta semana |
| Pacificador | 10 | Que tú, tus aliados y tus afiliados seáis **más del 25 %** de los jugadores activos |
| Belicista | 10 | Estar en guerra con más del 25 % de los jugadores activos |
| Lobo solitario | 20 | No tener a ningún otro jugador activo a menos de 15 km |

Sobre **Hippie**: cuentan como gasto ofensivo lanzar un misil y también el **mantenimiento de una base de misiles encendida**. Comprar misiles no cuenta.

### Gastos

- Mantenimiento por hora de cada estructura encendida o arrancando (ver [sección 6](#6-estructuras-reglas-comunes)).
- Si no puedes pagar una estructura, **se apaga sola** y recibes un informe.

### Vender

Todo se vende por el **50 %** de su valor: estructuras, sistemas que llevas, misiles e interceptores.

### «Valor» de un jugador

En la clasificación, el **Valor** es dinero + ataque + defensa + minas, contando construcciones, mejoras y munición. El número «x1,5» junto a un nombre compara su valor con el tuyo: x2 significa que vale el doble que tú.

---

## 6. Estructuras: reglas comunes

### Precios y datos

| Icono | Estructura | Precio | Mantenimiento | Vida |
|---|---|---:|---:|---:|
| ![icon_missile](manual_iconos/icon_missile.png) | Base de misiles | 700 € | 25 €/h | 100 PV |
| ![marker_missilesitenuke](manual_iconos/marker_missilesitenuke.png) | Base de misiles nuclear | 2.000 € | 25 €/h | 100 PV |
| ![icon_sam](manual_iconos/icon_sam.png) | Base SAM | 500 € | 15 €/h | 100 PV |
| ![icon_sentrygun](manual_iconos/icon_sentrygun.png) | Torreta centinela | 350 € | 10 €/h | 100 PV |
| ![icon_oremine](manual_iconos/icon_oremine.png) | Mina de mineral | 800 € | 5 €/h | 100 PV |

No hay límite de estructuras por jugador.

### Dónde se puede construir

- Siempre en tu **posición actual**, vivo y con GPS.
- A **más de 100 m de cualquier otra estructura**, sea tuya o de otro.
- A **más de 1 km de una torreta** de un jugador neutral o enemigo.

### Estados

| Estado | Qué significa | ¿Paga mantenimiento? | ¿Funciona? |
|---|---|:---:|:---:|
| **Arrancando** | 30 minutos tras construirla, encenderla o sufrir un pulso electromagnético | Sí | No |
| **Activa** | En marcha | Sí | Sí |
| **Apagada** | Parada por ti o por falta de dinero | No | No |
| **Desmantelándose** | Vendida; desaparece en 30 minutos y entonces cobras | No | No |

- El primer cobro llega **una hora** después de construirla, y luego cada hora que esté encendida.
- Encender cuesta volver a esperar 30 minutos, así que no merece la pena apagar una defensa por un rato.
- La recarga y la preparación de misiles **siguen avanzando aunque esté apagada**.
- Desmantelar **no se puede cancelar**, y mientras tanto pueden destruirla.

### Reparar

| Forma | Coste | Condición |
|---|---|---|
| Ir al sitio | Gratis | Pasar a menos de **100 m**, vivo. Se repara entera al momento. También funciona con las de tus aliados y afiliados |
| A distancia ![button_repair](manual_iconos/button_repair.png) | 10 € por PV | Solo las tuyas |

Las estructuras **no se curan solas**.

### Si la destruyen

Desaparece con todo lo que tenía cargado y deja **escombros** que cualquiera puede recoger (ver [sección 16](#16-botín-mineral-y-escombros)).

### Botones de la ficha de una estructura

| Icono | Qué hace |
|---|---|
| ![button_online](manual_iconos/button_online.png) / ![button_offline](manual_iconos/button_offline.png) | Encendida (tocar para apagar) / apagada (tocar para encender) |
| ![button_onoffmix](manual_iconos/button_onoffmix.png) | En un grupo: unas encendidas y otras no |
| ![button_decommission](manual_iconos/button_decommission.png) | Desmantelar y recuperar el 50 % |
| ![button_repair](manual_iconos/button_repair.png) | Reparar a distancia. Solo sale si está dañada |
| ![button_missile_target](manual_iconos/button_missile_target.png) | Atacarla con un misil |
| Nombre | Tócalo para ponerle nombre (máximo 12 caracteres). ![button_ok](manual_iconos/button_ok.png) guarda |

---

## 7. Cada estructura en detalle

### ![icon_missile](manual_iconos/icon_missile.png) Base de misiles

Guarda y lanza misiles contra cualquier punto que esté a su alcance.

- Huecos iniciales: **3 misiles**.
- Recarga inicial entre disparos: **2 minutos**.
- Solo dispara si está **activa** y tú estás vivo. No hace falta que estés cerca.
- Admite todos los misiles comprables **excepto los nucleares**.

### ![marker_missilesitenuke](manual_iconos/marker_missilesitenuke.png) Base de misiles nuclear

Igual que la anterior, pero admite misiles nucleares. Hay dos formas de tenerla:

| Forma | Coste total |
|---|---:|
| Construirla directamente | 2.000 € |
| Construir una normal y mejorarla ![upgrade_nuclear](manual_iconos/upgrade_nuclear.png) | 700 + 1.500 = 2.200 € |

Al conseguirla pierdes la protección, y todos los jugadores que no sean amigos a menos de **1.500 km** reciben el aviso «Escalada nuclear».

### ![icon_sam](manual_iconos/icon_sam.png) Base SAM

Dispara interceptores contra los misiles que te amenazan.

- Huecos iniciales: **6 interceptores**. Se construye **vacía**: hay que comprárselos.
- Recarga inicial entre disparos: **2 minutos**.
- Empieza en modo automático.

| Icono | Modo | Cuándo dispara sola |
|---|---|---|
| ![sam_mode_auto](manual_iconos/sam_mode_auto.png) | Automático | Siempre |
| ![sam_mode_semi](manual_iconos/sam_mode_semi.png) | Semiautomático | Solo si estás desconectado (más de 20 s sin contacto con el servidor) o muerto |
| ![sam_mode_manual](manual_iconos/sam_mode_manual.png) | Manual | No dispara nunca sola; la manejas tú |

El botón del modo activo está en verde. Solo te defiende **a ti y a tus estructuras**: no protege a tus aliados por su cuenta.

### ![icon_sentrygun](manual_iconos/icon_sentrygun.png) Torreta centinela

Defensa automática de corto alcance, sin munición que comprar.

| Dato | Valor |
|---|---|
| Alcance | 1 km |
| Probabilidad de acierto | 30 % por disparo |
| Recarga | 3 segundos ![gun_reloading](manual_iconos/gun_reloading.png) |
| Efecto en un jugador | Muerte instantánea |
| Efecto en un misil | Lo destruye |

- Dispara a **neutrales y enemigos** vivos y sin protección. Nunca a ti, a aliados, a afiliados ni a quien tenga pedida la entrada en tu alianza.
- Dispara a los misiles ajenos que pasen cerca, menos a los de amigos, salvo que te amenacen.
- En cada ráfaga dispara a **todos** los objetivos que tenga a su alcance, con una tirada para cada uno.
- Quedarse cerca es casi una sentencia: en un minuto hace unas 20 ráfagas.
- Contra misiles suele dar tiempo a 1 o 2 disparos, porque cruzan su zona en pocos segundos.

### ![icon_oremine](manual_iconos/icon_oremine.png) Mina de mineral

No da dinero directamente: suelta mineral en el mapa y hay que ir a recogerlo.

| Dato | Valor |
|---|---|
| Producción ![oremine_generate](manual_iconos/oremine_generate.png) | 1 montón por hora **activa** (el primero, 1 h 30 min después de construirla) |
| Dónde aparece | En un punto al azar a menos de 2 km |
| Valor | Al azar entre 0 y 1.500 € (media: unos 750 €) |
| Duración | Al azar entre 4 y 16 horas |

**Competencia** ![oremine_contest](manual_iconos/oremine_contest.png). Cada mina **activa** cercana, sea de quien sea, baja el valor máximo:

| Distancia a la otra mina | Efecto |
|---|---|
| Menos de 2 km | Se reduce a la mitad |
| De 2 a 4 km | Se multiplica por distancia ÷ 4 (a 3 km, queda el 75 %) |
| Más de 4 km | Nada |

Los efectos se acumulan: con dos minas a menos de 2 km te queda la cuarta parte. En la ficha, «1/2 (750 €)» quiere decir: 1 mina activa compitiendo de 2 que hay cerca, y 750 € de valor máximo por montón.

---

## 8. Sistemas que llevas encima

Van contigo, no pagan mantenimiento y no necesitan arrancar. Se pierden al morir.

| Icono | Sistema | Precio | Huecos | Recarga |
|---|---|---:|---:|---:|
| ![build_missile_launcher](manual_iconos/build_missile_launcher.png) | Misiles de crucero | 600 € | 3 | 2 min |
| ![build_sam_site](manual_iconos/build_sam_site.png) | Defensa aérea | 400 € | 6 | 2 min |

- Disparan desde **donde estés** en ese momento.
- El lanzador personal **no puede llevar misiles nucleares**.
- La defensa aérea personal es **siempre manual**: no dispara sola.
- Se mejoran igual que las bases y se venden con ![button_sell](manual_iconos/button_sell.png) al 50 %, al momento.

---

## 9. Mejoras, recarga y preparación

### Dos esperas distintas

| Espera | Qué es |
|---|---|
| **Preparación** | Cada misil recién comprado tarda un tiempo en estar listo, según su tipo. Todos se preparan a la vez |
| **Recarga** | Tras cada disparo, **todo el lanzador** espera antes de poder volver a disparar |

Iconos de recarga: ![missile_reloading](manual_iconos/missile_reloading.png) misiles, ![interceptor_reloading](manual_iconos/interceptor_reloading.png) interceptores.

### Mejora de recarga ![upgrade_reloading](manual_iconos/upgrade_reloading.png)

| Nivel | Recarga | Precio |
|---|---|---:|
| Inicial | 2 min | – |
| 1 | 1 min | 500 € |
| 2 | 30 s | 1.000 € |
| 3 (máximo) | 15 s | 2.000 € |

Completa cuesta 3.500 €.

### Mejora de huecos ![upgrade_slots](manual_iconos/upgrade_slots.png)

Cada mejora añade **3 huecos** y cuesta 500 € más que la anterior: 500, 1.000, 1.500, 2.000… El máximo práctico son 127 huecos.

| Mejoras | Base de misiles | Base SAM | Gasto acumulado |
|---:|---:|---:|---:|
| 0 | 3 | 6 | 0 € |
| 1 | 6 | 9 | 500 € |
| 2 | 9 | 12 | 1.500 € |
| 3 | 12 | 15 | 3.000 € |
| 4 | 15 | 18 | 5.000 € |

Son las mismas para las bases y para los sistemas que llevas encima.

Al vender no recuperas la mitad de todo lo gastado en mejoras: cada ampliación de huecos cuenta solo como 500 €, y de la recarga solo cuenta el último nivel.

### Los huecos

| Icono | Significado |
|---|---|
| ![button_add](manual_iconos/button_add.png) | Hueco vacío: tócalo para comprar |
| ![button_missile](manual_iconos/button_missile.png) | Misil cargado |
| ![button_nuke](manual_iconos/button_nuke.png) | Misil nuclear cargado |
| ![button_interceptor](manual_iconos/button_interceptor.png) | Interceptor cargado |

Tocar un hueco **listo** sirve para apuntar y disparar. **Mantenerlo pulsado** sirve para vender lo que contiene al 50 %.

---

## 10. Todos los misiles

### Iconos de características

| Icono | Característica | Qué hace |
|---|---|---|
| ![radiation_trefoil](manual_iconos/radiation_trefoil.png) | Nuclear | Deja radiación y lanza un pulso electromagnético. Necesita base nuclear |
| ![player_targetting](manual_iconos/player_targetting.png) | Seguimiento | Persigue al jugador elegido aunque se mueva |
| ![ecm_missile](manual_iconos/ecm_missile.png) | ECM (contramedidas) | Baja un 20 % la probabilidad de que lo intercepten |
| ![fast_missile](manual_iconos/fast_missile.png) | Rápido | Algunos interceptores no pueden alcanzarlo |

### Misiles convencionales

|  | Misil | Precio | Velocidad | Alcance | Radio | Daño máx. | Preparación | Extras |
|---|---|---:|---:|---:|---:|---:|---:|---|
| ![Enyo](manual_iconos/marker_missile.png) | **Enyo** | 300 € | 1.500 km/h | 5.000 km | 100 m | 100 | 10 min | – |
| ![Daisycutter](manual_iconos/tipo_10.png) | **Daisycutter** | 400 € | 1.500 km/h | 10.000 km | 400 m | 100 | 14 min | – |
| ![Lucky Strike](manual_iconos/marker_missile.png) | **Lucky Strike** | 400 € | 1.500 km/h | 22.000 km | 100 m | 100 | 14 min | – |
| ![Eris](manual_iconos/tipo_13.png) | **Eris** | 450 € | 1.500 km/h | 5.000 km | 400 m | 250 | 14 min | – |
| ![Erebus](manual_iconos/tipo_7.png) | **Erebus** | 550 € | 1.500 km/h | 10.000 km | 1 km | 250 | 18 min | – |
| ![Chaos](manual_iconos/tipo_9.png) | **Chaos** | 650 € | 1.500 km/h | 10.000 km | 1 km | 400 | 20 min | – |
| ![Typhon](manual_iconos/tipo_4.png) | **Typhon** | 733 € | 2.500 km/h | 22.000 km | 400 m | 250 | 20 min | – |
| ![Hunter Typhon](manual_iconos/tipo_3.png) | **Hunter Typhon** | 883 € | 2.500 km/h | 22.000 km | 400 m | 250 | 24 min | Seguimiento |
| ![Tartarus](manual_iconos/marker_missile.png) | **Tartarus** | 883 € | 2.500 km/h | 22.000 km | 1 km | 400 | 24 min | – |
| ![Super Erebus](manual_iconos/tipo_8.png) | **Super Erebus** | 900 € | 1.500 km/h | 10.000 km | 1 km | 250 | 26 min | Seguimiento, ECM |
| ![Surgeon](manual_iconos/tipo_14.png) | **Surgeon** | 920 € | 3.500 km/h | 22.000 km | 100 m | 250 | 20 min | Rápido |
| ![Hades](manual_iconos/marker_missile.png) | **Hades** | 970 € | 3.500 km/h | 22.000 km | 400 m | 250 | 22 min | Rápido |
| ![Texan](manual_iconos/tipo_6.png) | **Texan** | 1.470 € | 3.500 km/h | 22.000 km | 1 km | 400 | 34 min | Seguimiento, ECM, Rápido |

### Misiles nucleares

|  | Misil | Precio | Velocidad | Alcance | Radio | Pulso | Daño máx. | Preparación | Extras |
|---|---|---:|---:|---:|---:|---:|---:|---:|---|
| ![Hephaestus](manual_iconos/marker_missilenuke.png) | **Hephaestus** | 1.700 € | 1.500 km/h | 10.000 km | 1,5 km | 15 km | 500 | 36 min | Seguimiento, ECM |
| ![SCP-GEM](manual_iconos/marker_missilenuke.png) | **SCP-GEM** | 2.120 € | 3.500 km/h | 22.000 km | 5 km | 50 km | 500 | 36 min | Rápido |
| ![Brexit](manual_iconos/tipo_2.png) | **Brexit** | 2.183 € | 2.500 km/h | 22.000 km | 20 km | 200 km | 500 | 36 min | – |
| ![An-4118](manual_iconos/marker_missilenuke.png) | **An-4118** | 2.620 € | 3.500 km/h | 22.000 km | 20 km | 200 km | 500 | 42 min | ECM, Rápido |
| ![Boomski](manual_iconos/tipo_1.png) | **Boomski** | 2.683 € | 2.500 km/h | 22.000 km | 100 km | 1.000 km | 500 | 42 min | ECM |
| ![Luna Mk1](manual_iconos/marker_missilenuke.png) | **Luna Mk1** | 2.920 € | 3.500 km/h | 22.000 km | 100 km | 1.000 km | 500 | 44 min | ECM, Rápido |

El alcance de 22.000 km cubre todo el planeta.

### Misiles que no se pueden comprar

|  | Misil | Precio | Velocidad | Alcance | Radio | Pulso | Daño máx. | Preparación | Extras |
|---|---|---:|---:|---:|---:|---:|---:|---:|---|
| ![Shitty](manual_iconos/marker_missile.png) | **Shitty** | 650 € | 1.500 km/h | 5.000 km | 100 m | – | 100 | 18 min | Seguimiento, ECM |
| ![SCP-Gone](manual_iconos/marker_missilenuke.png) | **SCP-Gone** | 2.420 € | 3.500 km/h | 22.000 km | 20 km | 200 km | 500 | 38 min | Rápido |

El «Shitty» es un misil de pruebas que el administrador puede regalar desde la consola del servidor.

### Para qué va bien cada uno

| Objetivo | Opciones |
|---|---|
| Lo más barato | Enyo (300 €) |
| Destruir una estructura gastando poco | Eris (450 €) |
| Explosión grande por poco dinero | Erebus (550 €) o Chaos (650 €) |
| Objetivo a más de 10.000 km | Lucky Strike, Typhon, Tartarus, Hades, Surgeon… |
| Un jugador que se mueve | Super Erebus, Hunter Typhon, Texan, Hephaestus |
| Que sea difícil de interceptar | Texan: rápido y con contramedidas |
| Estructura suelta sin dañar lo de alrededor | Surgeon: 100 m de radio y muy rápido |

### Cuánto tarda en llegar

| Distancia | 1.500 km/h | 2.500 km/h | 3.500 km/h |
|---:|---:|---:|---:|
| 5 km | 12 s | 7 s | 5 s |
| 25 km | 1 min | 36 s | 26 s |
| 100 km | 4 min | 2 min 24 s | 1 min 43 s |
| 500 km | 20 min | 12 min | 8 min 34 s |
| 1.000 km | 40 min | 24 min | 17 min |
| 5.000 km | 3 h 20 min | 2 h | 1 h 26 min |
| 10.000 km | 6 h 40 min | 4 h | 2 h 51 min |
| 20.000 km | 13 h 20 min | 8 h | 5 h 43 min |

---

## 11. Cómo atacar, paso a paso

**Desde el objetivo:** toca un jugador, una estructura o un punto del mapa, pulsa ![button_missile_target](manual_iconos/button_missile_target.png) y elige uno de los misiles listos que llegan hasta allí.

**Desde el lanzador:** abre tu base o ![button_missiles](manual_iconos/button_missiles.png), toca un misil listo y luego toca el objetivo en el mapa.

Antes de disparar verás el tiempo de vuelo, la trayectoria y las zonas de explosión. ![button_fire](manual_iconos/button_fire.png) dispara y ![button_cancel](manual_iconos/button_cancel.png) cancela.

**Seguimiento:** si el misil lo permite y apuntas a un jugador, o a menos de 10 m de él, la línea se vuelve naranja y sale ![player_targetting](manual_iconos/player_targetting.png). Si apuntas a otro sitio, irá a ese punto fijo.

**No te dejará disparar si:**
- el objetivo está fuera de alcance;
- la explosión alcanzaría a ti, a un aliado, a un afiliado, a quien tenga una petición pendiente contigo, o a cualquiera de sus estructuras;
- el lanzador está recargando, el misil sigue preparándose o la base no está activa.

**Te pedirá confirmación si:**
- perderías tu protección;
- el único afectado está protegido (el misil no le haría nada);
- es mucho más débil que tú (menos del 20 % de tu valor);
- es mucho más fuerte (más del doble de tu valor).

El atacado y toda su alianza reciben el aviso en cuanto lanzas. Un misil en vuelo no se puede cancelar.

---

## 12. Daño de las explosiones

Al explotar, el juego calcula el daño **por separado** para cada jugador y estructura dentro del radio:

> Daño = daño máximo × número al azar entre 0 y 1 × (1 − distancia ÷ radio)

- En el **centro**, el daño medio es la mitad del máximo.
- A **medio radio**, como mucho la mitad del máximo.
- En el **borde**, casi nada.
- El daño máximo es solo el tope posible; no se alcanza casi nunca.

Probabilidad de matar o destruir **de un solo impacto en el centro exacto**, con el objetivo a vida completa:

| Daño máximo | Estructura (100 PV) | Jugador (200 PV) |
|---:|---:|---:|
| 100 | Casi 0 % | 0 % |
| 250 | 60 % | 20 % |
| 400 | 75 % | 50 % |
| 500 | 80 % | 60 % |

Por eso conviene lanzar varios: el daño se acumula hasta que el objetivo se repare o se cure.

La explosión daña a **cualquiera** que no esté protegido, incluidos tú y tus aliados si entráis en la zona con el misil ya lanzado.

---

## 13. Armas nucleares: radiación y pulso electromagnético

Un misil nuclear hace tres cosas al explotar:

1. **Explosión** con su radio y hasta 500 de daño.
2. **Radiación** ![radiation_trefoil](manual_iconos/radiation_trefoil.png) en ese mismo radio, durante un tiempo al azar entre **24 y 72 horas**. Quita 1 PV cada 6 minutos a todo jugador sin protección que esté dentro, también a ti. No afecta a las estructuras.
3. **Pulso electromagnético** en un radio **10 veces mayor**. Cada estructura encendida o arrancando tiene un **50 %** de probabilidad de reiniciarse, es decir, quedar 30 minutos sin funcionar.

> **Cuidado:** el pulso afecta también a **tus estructuras y a las de tus aliados**, y el juego no te avisa antes de lanzar. Con un Boomski o un Luna Mk1 alcanza 1.000 km.

Dentro de una zona radiactiva puedes curarte pagando, pero seguirás perdiendo vida hasta que salgas.

---

## 14. Todos los interceptores

|  | Interceptor | Precio | Velocidad | Alcance | Preparación | ¿Puede con todos? |
|---|---|---:|---:|---:|---:|---|
| ![Ludo](manual_iconos/marker_interceptor.png) | **Ludo** | 100 € | 3.000 km/h | 10 km | 6 min | No |
| ![Ailurid](manual_iconos/marker_interceptor.png) | **Ailurid** | 169 € | 3.000 km/h | 50 km | 8 min | No |
| ![Vespid](manual_iconos/marker_interceptor.png) | **Vespid** | 218 € | 4.000 km/h | 10 km | 8 min | Sí |
| ![Procyonid](manual_iconos/marker_interceptor.png) | **Procyonid** | 247 € | 3.000 km/h | 150 km | 10 min | No |
| ![Vulpid](manual_iconos/marker_interceptor.png) | **Vulpid** | 287 € | 4.000 km/h | 50 km | 10 min | Sí |
| ![Canid](manual_iconos/marker_interceptor.png) | **Canid** | 333 € | 3.000 km/h | 400 km | 12 min | No |
| ![Accipitrid](manual_iconos/marker_interceptor.png) | **Accipitrid** | 366 € | 4.000 km/h | 150 km | 12 min | Sí |
| ![Cathartid](manual_iconos/marker_interceptor.png) | **Cathartid** | 424 € | 3.000 km/h | 1.000 km | 14 min | No |
| ![Lophocyonid](manual_iconos/marker_interceptor.png) | **Lophocyonid** | 451 € | 4.000 km/h | 400 km | 14 min | Sí |
| ![Ursid](manual_iconos/tipo_12.png) | **Ursid** | 520 € | 3.000 km/h | 3.000 km | 16 min | No |
| ![Lupid](manual_iconos/tipo_11.png) | **Lupid** | 542 € | 4.000 km/h | 1.000 km | 16 min | Sí |
| ![Eschatol](manual_iconos/tipo_5.png) | **Eschatol** | 619 € | 3.000 km/h | 8.000 km | 18 min | No |
| ![Felid](manual_iconos/marker_interceptor.png) | **Felid** | 638 € | 4.000 km/h | 3.000 km | 18 min | Sí |
| ![Ragnarok](manual_iconos/tipo_5.png) | **Ragnarok** | 841 € | 4.000 km/h | 8.000 km | 22 min | Sí |

- El **alcance** se mide hasta donde está el misil en el momento de disparar.
- ![fast_missile](manual_iconos/fast_missile.png) en un interceptor significa que puede con **todos** los misiles. Son los de 4.000 km/h.

### Qué interceptor puede con qué misil

El interceptor tiene que ser **más rápido** que el misil:

| Interceptor | Misiles de 1.500 km/h | Misiles de 2.500 km/h | Misiles de 3.500 km/h |
|---|:---:|:---:|:---:|
| 3.000 km/h | Sí | Sí | **No** |
| 4.000 km/h | Sí | Sí | Sí |

Los misiles de 3.500 km/h son: Hades, Texan, Surgeon, SCP-GEM, An-4118 y Luna Mk1.

---

## 15. Cómo funciona la intercepción

### Probabilidad de derribo

Se tira una vez, cuando el interceptor alcanza al misil:

| Quién dispara | Misil normal | Misil con ECM |
|---|---:|---:|
| Base SAM automática | 60 % | 40 % |
| Tú, a mano | 75 % | 55 % |

El tipo de interceptor **no cambia** la probabilidad, solo el alcance y la velocidad. Uno barato acierta igual que uno caro.

| Interceptores lanzados al mismo misil | 60 % | 75 % | 40 % | 55 % |
|---:|---:|---:|---:|---:|
| 1 | 60 % | 75 % | 40 % | 55 % |
| 2 | 84 % | 94 % | 64 % | 80 % |
| 3 | 94 % | 98 % | 78 % | 91 % |

### Qué hace sola una base SAM

1. Comprueba si el misil **te amenaza**: si tú o alguna de tus estructuras estáis en su zona de explosión, o si te persigue. Con los nucleares cuentan también tus estructuras dentro del pulso electromagnético.
2. Busca entre todas tus bases SAM activas y recargadas un interceptor que tenga al misil a su alcance, sea más rápido y **llegue antes** de que el misil impacte.
3. Si hay varios, usa el **más barato**.
4. Lanza **uno solo** contra cada misil. Si falla y aún queda tiempo, lanza otro.

Si te lanzan varios misiles a la vez, la recarga manda: con 2 minutos entre disparos, una sola base SAM atiende a uno cada 2 minutos. Ayudan la mejora de recarga y tener varias bases.

### Interceptar a mano

Toca el misil enemigo y pulsa ![button_interceptor_target](manual_iconos/button_interceptor_target.png), o abre tu base SAM o ![button_interceptors](manual_iconos/button_interceptors.png), toca un interceptor listo y elige el misil.

- Puedes interceptar **cualquier** misil, también para defender a un aliado.
- Puedes lanzar varios contra el mismo.
- La app te impide disparar si el misil está fuera de alcance o es demasiado rápido, pero **no comprueba si llegarás a tiempo**: compara el tiempo de vuelo del interceptor con lo que le queda al misil.
- Si el misil desaparece antes, el interceptor se pierde.

### Consejo de defensa

Pon la base SAM cerca de lo que quieras proteger y mezcla interceptores: unos baratos de 3.000 km/h y alguno de 4.000 km/h para los misiles rápidos. Con alcances de 10 km apenas hay tiempo de reacción: un misil lento recorre 25 km por minuto.

---

## 16. Botín: mineral y escombros

| Tipo | De dónde sale | Valor | Duración |
|---|---|---|---|
| Mineral («Ore») | Minas | 0 a 1.500 € | 4 a 16 horas |
| Escombros («Rubble») | Estructuras destruidas | Del 40 al 70 % de su precio de venta | 2 a 5 días |

- Se recoge **solo** al pasar a menos de **100 m**, vivo y con la app abierta.
- Lo coge **quien llegue primero**, sea de quien sea.
- Si vas en marcha, el juego revisa todo el recorrido entre una posición y la siguiente, así que no te lo saltas por ir rápido.
- Tócalo en el mapa para ver cuánto vale y cuándo caduca.

Ejemplo: una base SAM sin mejoras ni munición vale 500 €, se vende por 250 € y deja entre 100 y 175 € de escombros.

---

## 17. Alianzas

### Crear una

Requisitos: estar vivo, **sin protección**, sin alianza y sin periodo de espera. No cuesta dinero.

- Nombre: hasta 32 caracteres, sin repetir. Descripción: hasta 140. Avatar opcional, pero da 25 €/h a cada miembro.
- Quien la crea es el primer **líder** ![icon_leader](manual_iconos/icon_leader.png).

### Unirse

1. Entra en la alianza y pulsa ![button_alliance_join](manual_iconos/button_alliance_join.png). Solo puedes tener una petición a la vez.
2. Un líder te acepta ![button_ok](manual_iconos/button_ok.png) o te rechaza ![button_not_ok](manual_iconos/button_not_ok.png).

No puedes pedirlo en plena batalla ni durante el periodo de espera.

### Qué ganas al estar en la misma alianza

- No os podéis lanzar misiles, y vuestras torretas no os disparan.
- Repararás gratis las estructuras de los demás al pasar a 100 m, y ellos las tuyas.
- Recibes un aviso cuando atacan a un aliado.
- Ves sus estructuras en el mapa.

El dinero, la munición y las bases SAM **no se comparten**.

### Qué puede hacer un líder

| Icono | Acción |
|---|---|
| Nombre, descripción y avatar | Cambiarlos tocándolos |
| ![button_ok](manual_iconos/button_ok.png) / ![button_not_ok](manual_iconos/button_not_ok.png) | Aceptar o rechazar a quien quiera entrar |
| ![button_promote](manual_iconos/button_promote.png) | Ascender a un miembro a líder. Puede haber varios, y **no se puede degradar** |
| ![button_kick](manual_iconos/button_kick.png) | Expulsar a un miembro. No se puede expulsar a otro líder ni a alguien en batalla |
| ![button_declare_war](manual_iconos/button_declare_war.png) | Declarar la guerra a otra alianza |
| ![button_propose_affiliation](manual_iconos/button_propose_affiliation.png) | Ofrecer afiliación a otra alianza |

### Salir ![button_alliance_leave](manual_iconos/button_alliance_leave.png)

No puedes irte en plena batalla. Al salir, ser expulsado o disolverse la alianza, esperas **12 horas** antes de entrar o crear otra.

**«En batalla»** significa tener un misil propio en vuelo, o que un misil vaya a explotar sobre ti o tus estructuras.

### Cuándo se disuelve

- Se queda sin miembros activos o sin líder. Si se va el único líder, se disuelve.
- **Aniquilación:** un misil o una torreta mata a un miembro y en ese momento no queda nadie vivo y sin protección.

> En una alianza de una sola persona, morir por un misil o una torreta la disuelve.

---

## 18. Guerras y afiliaciones

### Relaciones entre alianzas

| Icono | Relación | Cómo empieza | Cuándo acaba |
|---|---|---|---|
| – | Neutral | Por defecto | – |
| ![icon_affiliate](manual_iconos/icon_affiliate.png) | Afiliadas | Una la ofrece y la otra la acepta | El lunes, o si una se disuelve |
| ![icon_war](manual_iconos/icon_war.png) | En guerra | La declara un líder; es inmediata y no hace falta aceptarla | El lunes, o si una se disuelve |

- **Afiliadas:** no pueden atacarse, sus torretas se respetan y pueden repararse estructuras.
- No hay forma de romper una afiliación o una guerra antes de tiempo.
- No hace falta estar en guerra para atacar: a un neutral también puedes lanzarle misiles. La guerra añade el **marcador y el premio**.

### Quién gana la guerra

Cada alianza suma un punto por cada uno de estos cinco factores en que gane a la otra:

| Factor | Gana quien… |
|---|---|
| Bajas | mate a más jugadores del otro bando |
| Muertes | tenga menos muertes, por cualquier causa |
| Ingresos | haya recibido **menos** ingreso por hora (compensa a las alianzas pequeñas) |
| Eficiencia de ataque | gaste menos € por PV de daño causado |
| Eficiencia de defensa | gaste menos € por PV de daño recibido |

**Premio:** un tercio de todo lo que han gastado **las dos** alianzas en la guerra, repartido a partes iguales entre los miembros de la ganadora. Si empatan, nadie cobra. Si una se disuelve, gana la otra.

### Pantalla de guerra

Se abre tocando al enemigo en «En guerra con». Muestra las dos columnas, quién va ganando y el detalle de cada factor. «¡Basura!» en eficiencia quiere decir que aún no hay daño con el que calcularla. ![button_update](manual_iconos/button_update.png) actualiza los datos.

---

## 19. Todas las pantallas

### Construir ![button_build](manual_iconos/button_build.png)

Lista de estructuras con su precio. En rojo lo que no puedes pagar. Si estás demasiado cerca de otra estructura, te enseña cuáles te lo impiden. Si hay minas a menos de 4 km, te avisa.

| Icono | Construye |
|---|---|
| ![build_missile_launcher](manual_iconos/build_missile_launcher.png) | Base de misiles |
| ![build_missile_launcher_nukes](manual_iconos/build_missile_launcher_nukes.png) | Base nuclear |
| ![build_sam_site](manual_iconos/build_sam_site.png) | Base SAM |
| ![build_sentry](manual_iconos/build_sentry.png) | Torreta centinela |
| ![build_oremine](manual_iconos/build_oremine.png) | Mina |

### Comprar munición

Toca un tipo una vez por cada unidad que quieras. Abajo se suma la cantidad y el total. Los últimos 3 tipos que compraste salen arriba.

### Riqueza

Ingresos y costes por hora, total en 24 horas, cada bonificación y la lista de tus estructuras con su coste, huecos ocupados y tiempo hasta el próximo cobro. Desde ahí puedes encenderlas y apagarlas. Los iconos de abajo filtran por encendidas, apagadas y tipo.

### Avisos ![button_threats](manual_iconos/button_threats.png)

**Amenazas:** los misiles que van hacia ti, ordenados por tiempo hasta el impacto.

**Problemas** que puede mostrar:

| Icono | Problema |
|---|---|
| ![icon_sam](manual_iconos/icon_sam.png) | Sin defensa aérea: no tienes base SAM, torreta ni defensa personal |
| ![marker_missilesite](manual_iconos/marker_missilesite.png) | Sin capacidad de ataque: no tienes base de misiles ni lanzador |
| ![marker_loot](manual_iconos/marker_loot.png) | Gastas lo mismo o más de lo que ingresas |
| ![marker_loot](manual_iconos/marker_loot.png) | Límite de riqueza alcanzado o a punto |
| ![marker_player_dead](manual_iconos/marker_player_dead.png) | Estás muerto |
| ![radiation_trefoil](manual_iconos/radiation_trefoil.png) | Estás en zona radiactiva |

### Informes ![button_reports](manual_iconos/button_reports.png)

Hasta 100 informes pendientes. Los repetidos se agrupan en uno con el rango de fechas. Verdes = nuevos, rojos = ya vistos. Toca uno para ir al jugador implicado.

### Jugadores ![button_players](manual_iconos/button_players.png)

De 10 en 10, con buscador por nombre. Se puede ordenar por bajas, valor, riqueza, ataque, defensa, muertes, daño causado o daño recibido. Fondo destacado = conectado ahora. «Desaparecido» = más de 7 días sin entrar.

### Ficha de un jugador

Nombre, alianza, vida, **dinero**, valor comparado con el tuyo, última conexión, protección y estadísticas de la semana.

| Icono | Significado |
|---|---|
| ![icon_leader](manual_iconos/icon_leader.png) | Es líder de su alianza |
| ![icon_ally](manual_iconos/icon_ally.png) | Es tu aliado |
| ![icon_affiliate](manual_iconos/icon_affiliate.png) | Es afiliado |
| ![icon_war](manual_iconos/icon_war.png) | Es enemigo |
| ![button_show](manual_iconos/button_show.png) / ![button_hide](manual_iconos/button_hide.png) | Mostrar u ocultar sus estructuras en el mapa |
| ![button_promote](manual_iconos/button_promote.png) | Ascender a líder |
| ![button_kick](manual_iconos/button_kick.png) | Expulsar de la alianza |
| ![button_missile_target](manual_iconos/button_missile_target.png) | Atacarle |

Cualquiera puede ver el dinero, la vida y la posición de los demás, y el tipo y número de misiles e interceptores de sus bases.

### Alianzas ![button_diplomacy](manual_iconos/button_diplomacy.png)

Tu alianza arriba, o el botón ![button_alliance_create](manual_iconos/button_alliance_create.png) para crear una. Debajo, todas las demás de 5 en 5, con buscador. Se ordenan por miembros, valor, ataque o defensa. Si eres líder y hay peticiones, sale antes una pantalla para resolverlas.

### Ficha de un misil en vuelo

Tiempo hasta el impacto, velocidad, alcance, radio, daño máximo y lista de lo que hay en la zona de explosión. ![button_interceptor_target](manual_iconos/button_interceptor_target.png) para interceptarlo.

### Subir avatar

| Icono | Qué hace |
|---|---|
| ![button_upload](manual_iconos/button_upload.png) | Elegir una imagen del móvil |
| ![button_selfie](manual_iconos/button_selfie.png) | Hacer una foto |
| ![button_ok](manual_iconos/button_ok.png) / ![button_cancel](manual_iconos/button_cancel.png) | Guardar o cancelar |

Con dos dedos ajustas el recorte.

### Registro

Nombre de usuario, avatar, zona de privacidad ![button_privacy](manual_iconos/button_privacy.png), recuperar una cuenta con su código y ![button_register](manual_iconos/button_register.png) para entrar.

---

## 20. Ajustes y perfil

| Ajuste | Qué hace |
|---|---|
| Notificaciones | Activarlas, cada cuántos minutos se comprueba (mínimo 15), y si quieres avisos de escalada nuclear y de ataques a aliados |
| Probar notificación | Lanza una de prueba, con sirena |
| Unidades | Metros, yardas o pies; kilómetros, millas o millas náuticas; km/h, mph o nudos |
| Símbolo de moneda | Solo cambia cómo lo ves tú |
| Desactivar sonidos | Silencia los efectos |
| Iconos para agrupar | A partir de cuántos iconos juntos se forma un grupo (8 por defecto, 0 = nunca) |
| Zoom predeterminado | El zoom al centrar el mapa (15 por defecto) |
| Tema | «Launch» (verde y negro) o «Boring» |
| Idioma | El del móvil, español, inglés, portugués, ruso o indonesio |
| Cambiar nombre del jugador | Hasta 32 caracteres. ![button_ok](manual_iconos/button_ok.png) guarda |
| ![button_privacy](manual_iconos/button_privacy.png) | Zonas de privacidad |
| Avatar | Cambiar tu foto |
| Cerrar cuenta | Ver [sección 23](#23-inactividad-cierre-de-cuenta-y-expulsiones) |
| Ajustes de conexión | Dirección y puerto del servidor. No los toques |
| Copia de seguridad de la cuenta | Copiar tu código o restaurar una cuenta con él |

**Sobre los nombres:** deben tener al menos tres letras o números seguidos; si no, el servidor les añade un prefijo al azar. También cambia algunas palabrotas por otras.

**Sobre el código de cuenta:** es lo único que identifica tu cuenta. Quien lo tenga puede entrar como tú, y si lo pierdes al cambiar de móvil necesitarás al administrador.

---

## 21. Avisos y notificaciones

Con la app **abierta** todo llega al instante. Con la app **cerrada**, el móvil consulta al servidor cada 15 minutos o más (Android puede retrasarlo) y salta una sirena antiaérea si:

| Aviso | Cuándo |
|---|---|
| ¡Estás bajo ataque! | Un misil va hacia ti o tus estructuras, contando el pulso electromagnético de los nucleares |
| ¡Tu aliado está bajo ataque! | Lo mismo para un miembro de tu alianza |
| ¡Escalada nuclear! | Un jugador que no es amigo consigue una base nuclear a menos de 1.500 km |

> Un misil lanzado desde cerca llega en segundos o pocos minutos, **antes que el aviso**. Tu defensa de verdad es una base SAM en automático, con interceptores.

---

## 22. Ubicación y zonas de privacidad

- La app solo usa el GPS **mientras está abierta**. Al cerrarla, tu muñeco se queda en la última posición.
- Envía tu posición cada 5 segundos. Necesita una precisión de **250 m o mejor**.
- Todos los jugadores ven tu posición en el mapa.
- Las ubicaciones falsas de Android se ignoran, y los saltos de más de 1 km a más de 1.000 km/h avisan al administrador.

### Zonas de privacidad ![button_privacy](manual_iconos/button_privacy.png)

Sirven para que nadie sepa dónde vives.

1. Toca el mapa para crear una. Empieza con 100 m de radio, y llega hasta 1.000 m.
2. Al entrar en ella, los demás ven tu **última posición fuera** de la zona.
3. El aviso «Estás en una zona de privacidad» y el GPS en azul indican que está funcionando.

Se guardan solo en tu móvil. Mientras estás dentro, para el juego sigues en el punto de fuera: es donde construirías, donde te atacarían y donde recogerías botín. Centra la zona un poco desplazada de tu casa para que no se adivine.

---

## 23. Inactividad, cierre de cuenta y expulsiones

| Situación | Qué pasa |
|---|---|
| 7 días sin abrir la app | Pasas a «Desaparecido»: mueres, sales de tu alianza, pierdes la protección y dejas de ingresar. Tus estructuras siguen ahí y siguen gastando |
| Vuelves a entrar | Recuperas la cuenta y empieza a contar el tiempo de reaparición |
| 90 días sin entrar | Se borra el jugador con todo lo suyo, salvo si es administrador |
| Cerrar cuenta | Pasas a «Desaparecido» al momento. Si vuelves antes de 90 días, la recuperas |
| Cerrar cuenta con un misil a punto de darte | Cuenta como muerte, los atacantes se apuntan la baja y esperas **24 horas** en vez de 30 minutos |

### Expulsiones

| Tipo | Efecto |
|---|---|
| Temporal ![ban_temp](manual_iconos/ban_temp.png) | La primera dura 1 hora y cada una siguiente 4 veces más: 4 h, 16 h, 64 h… La duración va bajando muy despacio con el tiempo |
| Permanente ![ban_perm](manual_iconos/ban_perm.png) | No puede volver a entrar. Se destruyen sus misiles en vuelo, se apagan sus estructuras y se devuelve el dinero a quien estuviera interceptándolos |

A un administrador no se le puede expulsar.

---

## 24. Opciones de administrador

En la ficha de cualquier jugador, mantén pulsado ![button_settings](manual_iconos/button_settings.png):

| Opción | Uso |
|---|---|
| Datos del usuario | ID, IP, tipo de conexión, comprobaciones del dispositivo, estado de expulsión y avisos pendientes |
| ![ban_temp](manual_iconos/ban_temp.png) Expulsión temporal | Hay que escribir un motivo |
| ![ban_perm](manual_iconos/ban_perm.png) Expulsión permanente | Por varias cuentas, o por GPS falso y emuladores |
| Restablecer avatar | Quita una imagen inapropiada |
| ![name_reset](manual_iconos/name_reset.png) Restablecer nombre | Cambia un nombre inapropiado |

Todas piden **mantener pulsado**. Además recibes informes marcados con «[Admin]» sobre posibles trampas. Los comandos de la consola del servidor están en `GUIA_ADMIN.md`.

---

## 25. Calendario: qué pasa y cuándo

| Cuándo | Qué pasa |
|---|---|
| Cada segundo | Se mueven los misiles y se calculan defensas y explosiones |
| Cada 5 segundos | Tu app envía tu posición |
| Cada 6 minutos | −1 PV a quien esté en zona radiactiva |
| Cada 15 minutos | +1 PV a quien esté herido y fuera de la radiación |
| Cada hora en punto | Se cobran los ingresos |
| Cada hora de cada estructura | Se paga su mantenimiento |
| Cada hora de cada mina activa | Sale un montón de mineral |
| Cada 2 horas | El servidor guarda la partida |
| **Lunes a las 00:00 GMT** (01:00 en España en invierno, 02:00 en verano) | Terminan las guerras y se pagan los premios, se anulan las afiliaciones y las peticiones de afiliación, y se ponen a cero bajas, muertes, gastos y daño |

---

## 26. Rarezas del juego que conviene saber

Son comportamientos del código original que siguen igual:

1. **La protección de novato no existe en la práctica.** La configuración dice 2 días, pero el código no usa ese valor: los nuevos tienen las mismas 12 horas que cualquiera al reaparecer.
2. **La eficiencia de defensa premia recibir más daño**, porque divide lo gastado entre el daño recibido.
3. **Con pocos jugadores, «Pacificador» sale gratis:** tú cuentas como amigo, así que con 3 jugadores o menos ya superas el 25 %.
4. **Los puntos, el campeón y los veteranos** semanales están desactivados en el código, aunque queden textos sobre ellos.
5. **Los avisos internos para administradores** (los que empiezan por [Admin] y alguno más) siguen en inglés.
6. Dentro de los archivos hay iconos de cosas que **no están en el juego**: cañones, sabotaje, bases subterráneas o mejoras de vida y de arranque.

Corregido el 12 de diciembre de 2026 (hace falta el APK nuevo):

- Al tocar un jugador en el mapa se abre su ficha.
- Una base SAM en modo manual ya no dispara nunca sola, tampoco si estás muerto.
- El texto de «Bajas semanales» dice bien la siguiente meta y lo que ganarás.
- En las guerras, el mantenimiento de las defensas cuenta como gasto de defensa.
- Los sucesos y los informes salen en el idioma de la app.
- Se ha quitado el botón «Rechazar y declarar la guerra», que no funcionaba. Rechaza la oferta y después declara la guerra como siempre.

---

## 27. Chuleta de números

| Concepto | Valor |
|---|---|
| Dinero inicial / límite de ingresos | 10.000 € / 40.000 € |
| Ingreso básico | 350 €/h |
| Vida de jugador / estructura | 200 / 100 PV |
| Curarse / reparar a distancia | 15 € / 10 € por PV |
| Reaparición / protección | 30 min / 12 h |
| Arranque / desmantelado | 30 min / 30 min |
| Separación entre estructuras | 100 m |
| Recoger botín y reparar gratis | 100 m |
| Torreta | 1 km, 30 %, cada 3 s |
| Mina | 2 km, hasta 1.500 € cada hora |
| Interceptar en automático / a mano / con ECM | 60 % / 75 % / −20 % |
| Recarga | 2 min → 1 min → 30 s → 15 s |
| Radiación | 24 a 72 h, −1 PV cada 6 min |
| Pulso electromagnético | 10 × radio, 50 % de reinicio |
| Escalada nuclear | 1.500 km |
| Espera entre alianzas | 12 h |
| Desaparecido / borrado | 7 días / 90 días |
| Valor de venta | 50 % |
