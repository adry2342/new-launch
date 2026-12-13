# Análisis completo de New Launch

Fecha: 12 de diciembre de 2026. Basado en el código, en la configuración de vuestro servidor (`deploy/config.production.xml`), en pruebas en el emulador y en el estado real del VPS. No he cambiado nada del juego para hacer este análisis.

**Resumen en cinco frases**

1. El juego funciona y es estable para un grupo de amigos; el servidor apenas consume recursos.
2. Está pensado para jugadores **lejanos entre sí** (países y continentes). A distancias cortas el ataque gana casi siempre, y algunas armas se vuelven abusivas.
3. Se puede adaptar a ciudades cercanas **solo cambiando la configuración del servidor**, sin APK nuevo, pero hay que retocar varias cosas a la vez, no solo la velocidad.
4. La economía es generosa: falta dinero solo al principio, y atacar casi nunca sale rentable.
5. La seguridad es la de un juego de 2017: aguanta entre amigos, pero no aguantaría a alguien decidido a hacer trampas. Hay arreglos concretos y baratos.

---

## 1. Iconos de misiles en vuelo

Probado en el emulador con la app recién instalada y los **21 misiles y 14 interceptores** en el aire a la vez:

- Todos se dibujan, con el tinte de su bando (blanco neutral, verde tuyo, rojo enemigo).
- Los 11 que tienen dibujo propio se descargan del servidor la primera vez y se guardan en el móvil.
- Tocar un misil en vuelo abre su ficha.

Detalles menores:
- Typhon y Hunter Typhon son grises y se ven poco sobre el mapa oscuro.
- En la ficha del misil: «24days» sin traducir y el orden «Texan Misil de Luis».

---

## 2. Economía

### Ingresos

Un jugador normal vivo, con avatar, en una alianza con avatar y con una defensa encendida cobra unos **500 €/hora, unos 12.000 €/día**. El ingreso por hora se para al llegar a **40.000 €**.

| Fuente | Cuánto da | Comentario |
|---|---|---|
| Ingreso por hora | ~500 €/h | Constante y sin esfuerzo |
| Minas | ~750 € de media por montón, 1 montón/hora | Es **lo que más da**: una mina cuesta 800 € y se paga con el primer montón |
| Escombros | 40–70 % de la venta de lo destruido | Poco |
| Premio de guerra | Un tercio de lo que gastan **las dos** alianzas | Puede ser mucho |

**Conclusión:** no está rota, pero sobra dinero a medio plazo. Las minas dominan sobre todo lo demás, y el que más camina es el que más gana. Eso encaja con un juego de ubicación, pero castiga a quien no se mueve.

### Coste de atacar frente a defender

Cuántos impactos **en el centro exacto**, de media, hacen falta para destruir algo (es el mejor caso: fuera del centro hacen falta más):

| Misil | Precio | Para destruir una estructura (100 PV) | Para matar a un jugador (200 PV) |
|---|---:|---|---|
| Enyo | 300 € | ~2,7 impactos ≈ 815 € | ~4,7 ≈ 1.400 € |
| Eris | 450 € | ~1,5 ≈ 670 € | ~2,2 ≈ 1.000 € |
| Chaos | 650 € | ~1,3 ≈ 835 € | ~1,6 ≈ 1.070 € |

Interceptar cuesta desde **100 €** (Ludo) con un 60 % de acierto.

**Conclusión:** defender es unas **3 o 4 veces más barato** que atacar, y destruir algo casi nunca recupera lo gastado. Se ataca por diversión o por la guerra semanal, no por dinero.

---

## 3. Equilibrio de las armas

### Misiles

| Problema | Detalle | Propuesta |
|---|---|---|
| **Enyo, Daisycutter y Lucky Strike sobran** | Con 100 de daño máximo casi nunca destruyen nada. El Eris es mejor en todo por 150 € más | Subir su daño o bajarles el precio |
| **Nucleares grandes, demasiado baratos por superficie** | Un Boomski (2.683 €) arrasa hasta 100 km de radio y reinicia estructuras hasta 1.000 km | Subir mucho su precio, o quitar el Boomski y el Luna en una partida regional |
| **Contrapeso natural** | No puedes disparar si tú o tus amigos estáis dentro de la explosión, así que entre vecinos los nucleares grandes no se pueden usar | Bien así |
| **Seguimiento + ECM + rápido** (Texan) | Es el mejor misil en ataque, pero su precio (1.470 €) es razonable | Bien así |

### Defensa: ¿puede uno contra muchos?

- Cada base SAM dispara **un interceptor por recarga** (2 min; 15 s con la mejora completa).
- Una base de misiles también dispara uno por recarga. Así que **una SAM mejorada frena más o menos a un lanzador mejorado**.
- **A gran distancia** (cientos o miles de km) el misil tarda minutos u horas y la SAM tiene muchos intentos: a 1.000 km casi nada pasa.
- **A corta distancia** (menos de 50 km) solo hay tiempo para un intento o ninguno: el ataque gana.

**Uno contra muchos:** sí, si está lejos y tiene varias SAM mejoradas y bien cargadas. Si los atacantes están cerca, no.

### Torreta centinela: el arma más peligrosa entre vecinos

- Mata **al instante** con un 30 % cada 3 segundos, a 1 km.
- Si alguien la construye junto a tu casa o tu trabajo, **mueres cada vez que estés allí**, y tampoco puedes construir a menos de 1 km de ella.
- Cuesta 350 €.

Es lo primero que cambiaría para jugar en la misma ciudad: bajar el acierto o el alcance, o que quite vida en vez de matar.

### Otros tiempos

| Tiempo | Valor | Opinión |
|---|---|---|
| Arranque de estructuras | 30 min | Bien: evita construir en pleno ataque |
| Reaparecer | 30 min | Bien |
| Protección al reaparecer | 12 h | Larga, pero tú decidiste dejarla así |
| Recarga inicial | 2 min | Bien a larga distancia; a corta pesa mucho |
| Preparación de misiles | 10–44 min | Bien |
| Separación entre estructuras | 100 m | **Bien**: con más espacio, una explosión de 400 m daría a menos cosas y las bases se volverían demasiado seguras. Lo dejaría igual |

---

## 4. ¿Sirve para ciudades cercanas?

**Tal como está, no.** Un misil lento recorre 25 km por minuto: entre ciudades a 50 km llega en 2 minutos, antes de que el aviso al móvil tenga tiempo de saltar.

**Se puede adaptar sin APK nuevo.** Las velocidades, alcances, radios, precios y tiempos están en la configuración del servidor, y la app se la descarga sola al conectarse (lo comprobé al poner velocidades de prueba).

Propuesta de **«modo regional»**: dividir entre 10 las velocidades de misiles e interceptores y ajustar a la vez lo que depende de ellas.

| Distancia | Ahora (1.500 km/h) | Regional (150 km/h) |
|---:|---:|---:|
| 5 km | 12 s | 2 min |
| 20 km | 48 s | 8 min |
| 50 km | 2 min | 20 min |
| 200 km | 8 min | 1 h 20 min |

Hay que cambiarlo **todo a la vez**, porque si no se rompe otra cosa:
- **Alcance de interceptores**: dividir también entre 10.
- **Torretas**: un misil lento tarda 24 s en cruzar su zona y lo derribaría casi siempre. Hay que bajar su acierto o subir su recarga.
- **Radios de nucleares**: bajarlos mucho, o los grandes quedarían inútiles (no se pueden disparar si te alcanzan).
- **Alcance de misiles**: con 5.000 km sobra; no hace falta tocarlo.

**Bajar las recargas en vez de las velocidades no es buena idea:** daría más disparos a los dos bandos, pero el misil seguiría llegando antes que el aviso.

Lo recomendable es preparar una configuración regional, probarla en local con bots y aplicarla en una partida nueva. No hay que rehacer el juego.

---

## 5. Guerras semanales y otras formas de competir

**Cómo están:** gana quien supere al otro en más de cinco factores (bajas, muertes, ingresos, eficiencia de ataque y de defensa). El premio es un tercio de todo lo gastado por los dos bandos.

**Problemas:**
- Hacen falta al menos dos alianzas con gente: **siendo dos o tres jugadores no tiene sentido**.
- La eficiencia de defensa premia recibir más daño.
- Acaban el lunes a la medianoche de Londres (la 1:00 en España), no a vuestra hora.

**Puntos, campeón y veteranos:** te dije que el autor había borrado cómo se ganan los puntos. **Me corrijo:** la configuración aún tiene los valores (1 punto por PV de daño, 1.000 por matar, 500 por destruir una estructura, −500 por morir, 25 por recoger botín, 50 por interceptar a mano, y el fuego amigo resta el doble). Lo que no existe es el código que los aplica. Activarlo es un trabajo mediano y casi todo en el servidor.

**¿Popularidad o carisma?** No lo recomiendo con pocos jugadores: votarse entre amigos se pacta enseguida y acaba aburriendo.

**Lo que funcionaría mejor con pocos jugadores:**
- **Objetivos en el mapa:** un «botín grande» semanal en un punto al azar entre los jugadores, que gana quien llegue primero. Usa lo que ya existe (el botín).
- **Clasificación con los puntos que ya están en la configuración**, cuando seáis 4 o más.

---

## 6. Ubicaciones visibles

- Las **estructuras** de neutrales y afiliados están ocultas por defecto; las de enemigos se ven. Me parece bien: sin verlas no habría a qué apuntar.
- Tu **posición en directo** la ve todo el mundo. Entre amigos de la misma ciudad es lo más delicado del juego: dice dónde vives y dónde estás. La zona de privacidad ayuda, pero hay que configurarla.
- Opción a considerar: mostrar la posición de los demás con unos minutos de retraso o redondeada a unos cientos de metros.

---

## 7. El código

| Pregunta | Respuesta |
|---|---|
| ¿Es espagueti? | **Moderado.** Hay archivos enormes (servidor 4.500 líneas, pantalla principal 3.300), código repetido y ninguna prueba automática. Pero la estructura es coherente y se entiende |
| ¿Se puede mantener? | Sí, para cambios pequeños y medianos como los que hemos hecho |
| ¿Se puede ampliar? | Sí, con cuidado: cada cosa nueva toca servidor, app y protocolo |
| ¿Lavado de cara visual? | **Sí, sin reescribir.** La interfaz usa colores y temas centralizados, así que se pueden cambiar colores, tipografía, iconos y botones por partes. Un rediseño completo y moderno sí sería mucho trabajo |

---

## 8. El servidor

**Estado medido hoy en el VPS:**

| Dato | Valor |
|---|---|
| Memoria del juego | ~130 MB de los 24 GB del VPS |
| CPU | 7 segundos de CPU en 43 minutos de funcionamiento |
| Copias de seguridad | Cada 2 horas, en el mismo disco |
| Reinicio si se cae | Sí, automático (systemd) |

**Consume muy poco.** Aguantaría decenas de jugadores sin notarse.

**Riesgos y recomendaciones:**
- **Copias en el mismo disco:** si el disco o la cuenta del proveedor fallan, se pierde todo. Recomiendo copiar el `game.xml` fuera del VPS una vez al día (por ejemplo, a tu PC).
- **Guardado no atómico:** el juego escribe directamente encima de `game.xml`. Si se cortara en ese instante, el archivo quedaría roto. Las copias cada 2 horas lo cubren; arreglarlo es fácil (escribir en otro archivo y renombrar).
- **Si el reloj de juego sufre un error grave de memoria, se para** sin cerrarse, y el reinicio automático no salta. Se puede vigilar.
- **Los registros guardan las posiciones de todos.** Útil para el administrador, pero son datos sensibles: conviene borrarlos cada cierto tiempo (ya hay una limpieza programada).

---

## 9. Seguridad y trampas (resumen y defensas)

Entre amigos el riesgo real es bajo. Todo lo de esta sección necesita **una app modificada** o herramientas técnicas, no se puede hacer desde la app normal.

| Riesgo | Qué pasa | Gravedad | Defensa |
|---|---|---|---|
| **El servidor se fía de algunos datos de la app** | Algunas acciones no comprueban en el servidor todo lo que comprueba la app (de quién es una estructura, el alcance del misil, si el misil tiene seguimiento) | Alta | Añadir esas comprobaciones en el servidor. Es el arreglo más importante y es pequeño |
| **GPS falso** | El servidor lo detecta a veces, pero solo avisa al administrador; no lo bloquea | Media | Mirar los avisos [Admin]; opcionalmente, rechazar saltos imposibles |
| **Caída del servidor a propósito** | No hay límites de tamaño de mensaje, de conexiones ni de subidas de avatar | Media | Límites en el código y en el cortafuegos del VPS; el reinicio automático ya existe |
| **Dinero duplicado** | Cada mensaje se atiende en paralelo y las operaciones de dinero no se bloquean entre sí; podría duplicarse algo en casos raros | Baja-media | Hacer que las compras y ventas se atiendan de una en una |
| **Robo de cuenta** | La conexión no va cifrada y la cuenta es un código | Baja entre amigos | No compartir el código de cuenta; cifrar la conexión sería un cambio grande |
| **Inmortalidad** | No he encontrado forma de ser inmortal fuera de la protección normal | – | – |

**Prioridad si quieres que lo arregle:** 1) comprobaciones en el servidor, 2) límites contra caídas, 3) compras de una en una. Todo es solo servidor: no hace falta APK nuevo.

---

## 10. Más cosas que no preguntaste

1. **El aviso de ataque con la app cerrada** se comprueba como mucho cada 15 minutos (límite de Android). Contra un misil que llega en 1 minuto no avisa a tiempo.
2. **Pedir entrar en una alianza te protege** de sus misiles y torretas mientras no te rechacen.
3. **En una alianza de una persona, morir la disuelve**, y luego esperas 12 h para crear otra.
4. **El mineral lo recoge quien llegue primero**, sea de quien sea la mina. Puede dar piques divertidos o rabia.
5. **El ingreso se cobra a la hora en punto de Londres**, no de España (da igual en la práctica, salvo en verano).
6. **El tope de 40.000 €** frena acumular, pero el botín y las ventas lo superan.
7. **La intercepción a mano no comprueba si llegará a tiempo:** se puede gastar un interceptor para nada.
8. **Con la protección de 12 h** puedes construir y prepararlo todo sin riesgo; solo la pierdes al atacar.
9. **Los misiles de un jugador muerto siguen volando**, y sus bases SAM en automático siguen defendiendo.
10. **El Eris no muestra su dibujo propio**: su icono no está en el servidor.
11. **Typhon y Hunter Typhon** casi no se ven sobre el mapa oscuro.
12. **No hay chat.** El autor lo planeó y nunca lo hizo; con un grupo de WhatsApp basta.
13. **No hay tutorial** que funcione: el manual lo sustituye.
14. **Los textos de alguna ficha** (días, «NINGUNA», orden de palabras) quedan raros en español.
15. **El juego no tiene límite de estructuras.** Con mucho dinero se puede llenar una zona; la separación de 100 m lo frena un poco.
16. **Los nucleares también apagan tus cosas** (ya está en el manual).
17. **Sin pruebas automáticas**, cada cambio hay que probarlo a mano con bots y el emulador, como venimos haciendo.

---

## 11. Camino recomendado

Por orden de valor y riesgo:

1. **Seguridad del servidor** (sección 9): pequeño, solo servidor, evita disgustos.
2. **Copia diaria de la partida fuera del VPS.**
3. **Decidir la escala**: si jugáis en la misma zona, preparar el «modo regional» en configuración y probarlo.
4. **Torreta centinela** menos letal, sobre todo si jugáis cerca.
5. **Retocar los misiles flojos** (Enyo, Daisycutter, Lucky Strike) y el precio de los nucleares grandes.
6. **Retoques de textos e iconos** (Eris, Typhon, ficha del misil).
7. Más adelante: puntos semanales o eventos de botín grande, mejoras de vida y arranque, lavado de cara visual.

Para afinar los pasos 3 a 5 necesito saber **a qué distancia vivís unos de otros, cuántos vais a jugar y cuánto os movéis al día**.
