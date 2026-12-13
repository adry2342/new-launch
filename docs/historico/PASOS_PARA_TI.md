# Cosas que solo puedes hacer tú (cuentas a tu nombre)

## A) Clave de Google Maps (≈10 min)

1. Entra en https://console.cloud.google.com/ con tu cuenta de Google.
2. Arriba: selector de proyecto → **Nuevo proyecto** → nombre `New Launch` → Crear.
3. Menú → **APIs y servicios → Biblioteca** → busca **Maps SDK for Android** → **Habilitar**.
   (Te pedirá activar facturación con tarjeta. El SDK de mapas para Android no cobra por uso en móvil; es solo verificación.)
4. Menú → **APIs y servicios → Credenciales** → **Crear credenciales → Clave de API**.
5. Pulsa la clave creada → **Restricciones de aplicación: Apps para Android** → **Añadir**:
   - Nombre del paquete: `com.newlaunch.game`
   - Huella SHA-1: la de tu firma (`keytool -list -v -keystore <tu-firma>.jks`)
   - En "Restricciones de API" marca solo **Maps SDK for Android**. Guardar.
6. Copia la clave (empieza por `AIza...`) y pégamela en el chat.

## B) Servidor gratis en Oracle Cloud (≈20-30 min)

1. Regístrate en https://www.oracle.com/cloud/free/ (pide tarjeta solo para verificar; elige como región de inicio una cercana, p. ej. **Madrid** o **Frankfurt** — no se puede cambiar luego).
2. En la consola: **Compute → Instances → Create instance**.
   - Nombre: `newlaunch`
   - Image: **Ubuntu 24.04** (o 22.04)
   - Shape: **Ampere (VM.Standard.A1.Flex)**, 1 OCPU y 6 GB RAM (gratis). Si dice "out of capacity", prueba **VM.Standard.E2.1.Micro** (AMD, también gratis).
   - Networking: deja que cree la red virtual (VCN) con **IP pública asignada**.
   - SSH keys: elige **Generate a key pair for me** y **descarga la clave privada** (archivo `.key`). Guárdala en `C:\NEW LAUNCH\keystore\`.
   - Create.
3. Cuando esté en verde ("Running"), copia la **Public IP address**.
4. Abre el puerto del juego: en la instancia → la **Subnet** → **Security List** por defecto → **Add Ingress Rules**:
   - Source CIDR: `0.0.0.0/0`, IP Protocol: **TCP**, Destination port: **30069** → Add.
5. Dime en el chat: la **IP pública** y que la clave está en `C:\NEW LAUNCH\keystore\` (con su nombre de archivo). El resto (Java, servicio 24/7, cortafuegos, copias de seguridad) lo hago yo por SSH.

## C) Guarda una copia de seguridad de `C:\NEW LAUNCH\keystore\`
Contiene la llave de firma de la app. Si se pierde, no se podrán instalar actualizaciones encima de la app de tus amigos (tendrían que desinstalar y perder su cuenta). Cópiala a un USB o a tu nube.
