# Bitácora de Desarrollo

---

## Entrada 1: Configuración Inicial, Login y Formulario de Registro
* **Fecha:** 05/11/2026
* **Qué se avanzó:** 
  * Implementación de la pantalla de inicio de sesión (`LoginActivity`) y el formulario de registro de un nuevo vecino (`RegistroActivity`).
  * Organización de estilos, colores, dimensiones y textos de la interfaz en los archivos de recursos (`strings.xml`, `colors.xml`, `themes.xml`, `dimens.xml`).
  * Configuración del flujo de navegación entre `LoginActivity` y `RegistroActivity` utilizando `Intent`.
* **Dificultad aparecida:** 
  * Error de compilación en Gradle referente al enlazado de recursos de Android (`AAPT: error: resource style/ProyectoAPP not found`).
* **Cómo se resolvió:** 
  * Se identificó que AAPT buscaba implícitamente un estilo padre llamado `ProyectoAPP` debido al uso de notación por punto (`ProyectoAPP.Campo`, `ProyectoAPP.BotonPrincipal`). Se resolvió agregando la definición del estilo base `<style name="ProyectoAPP" />` en `themes.xml`.

---

## Entrada 2: Creación del Paquete de Dominio (Model) y Simplificación de Interfaz
* **Fecha:** 05/11/2026
* **Qué se avanzó:** 
  * Creación del paquete `model` con las clases de dominio `Usuario` y `Publicacion`, las enumeraciones `Modalidad` y `EstadoPublicacion`, y la fuente de datos en memoria `DatosEjemplo`.
  * Simplificación de los campos de contraseña en las vistas XML y estandarización del estilo del código.
* **Dificultad aparecida:** 
  * Presencia del icono visual del ojo (`password_toggle`) en las entradas de contraseña que recargaba la vista en la evaluación básica, así como incompatibilidad con formatos de comentarios Javadoc extensos.
* **Cómo se resolvió:** 
  * Se removieron los atributos `app:endIconMode="password_toggle"` en `activity_login.xml` y `activity_registro.xml`.
  * Se unificaron los comentarios en todo el código fuente Java utilizando exclusivamente la sintaxis de una sola línea (`// comentario`).

---

## Entrada 3: Implementación del Paquete View, RecyclerView y MainActivity
* **Fecha:** 05/11/2026
* **Qué se avanzó:** 
  * Creación del paquete `view` con el adaptador de lista `PublicacionAdapter` y la clase auxiliar `EtiquetasUi`.
  * Diseño de las vistas `item_publicacion.xml` y `activity_main.xml`, e integración en `MainActivity` para mostrar publicaciones y filtrar por categoría.
  * Registro de la actividad `MainActivity` en `AndroidManifest.xml` y transferencia de datos del usuario mediante `Intent.putExtra`.
* **Dificultad aparecida:** 
  * El emulador de Android Studio quedó en estado congelado (`offline`), lanzando errores al intentar instalar y ejecutar la aplicación desde la IDE.
* **Cómo se resolvió:** 
  * Se reinició el servicio ADB desde la terminal (`adb kill-server` y `adb start-server`) y se ejecutó un reinicio en frío (*Cold Boot*) del dispositivo virtual desde el *Device Manager* de Android Studio para restablecer la comunicación.

---

## Entrada 4: Creación de Pantalla de Detalle y Menú de Opciones
* **Fecha:** 10/11/2026
* **Qué se avanzó:** 
  * Creación de `DetallePublicacionActivity` y serialización del modelo `Publicacion`.
  * Configuración del menú de opciones superior (`menu_principal.xml`) y la pantalla de perfil (`PerfilActivity`).
* **Dificultad aparecida:** 
  * Advertencias de deprecación al recuperar objetos serializables mediante Intents.
* **Cómo se resolvió:** 
  * Se aplicó la anotación `@SuppressWarnings("deprecation")` para mantener un código limpio y sin warnings de compilación.

---

## Entrada 5: Implementación del Gestor SQLite (BDProyecto)
* **Fecha:** 14/11/2026
* **Qué se avanzó:** 
  * Creación de la clase `BDProyecto` extendiendo `SQLiteOpenHelper` para la persistencia local.
  * Definición de la estructura de la tabla de publicaciones y sentencias SQL para el almacenamiento offline.
* **Dificultad aparecida:** 
  * Manejo de tipos de datos en los cursores de SQLite.
* **Cómo se resolvió:** 
  * Se utilizó `getColumnIndexOrThrow` para prevenir excepciones por columnas no encontradas al leer de la base de datos.

---

## Entrada 6: Integración del CRUD y Reglas de Negocio en el Modelo
* **Fecha:** 16/11/2026
* **Qué se avanzó:** 
  * Conexión de `BDProyecto` en `MainActivity` para consulta en tiempo real y en `PublicarActivity` para inserción permanente.
  * Centralización de reglas de negocio (`esValida()` y `cumpleReglaModalidad()`) dentro del modelo `Publicacion`.
* **Dificultad aparecida:** 
  * Sincronización de datos iniciales en el primer arranque de la aplicación.
* **Cómo se resolvió:** 
  * Se añadió un método de verificación en `MainActivity` que inserta los datos de ejemplo si la base de datos se encuentra vacía.

---

## Entrada 7: Optimización y Migración de Layouts a ConstraintLayout Plano
* **Fecha:** 18/11/2026
* **Qué se avanzó:** 
  * Migración de todos los archivos XML de diseño (`activity_main.xml`, `activity_login.xml`, `activity_registro.xml`, `activity_perfil.xml`, `activity_publicar.xml`, `activity_detalle_publicacion.xml`, `item_publicacion.xml`) hacia estructuras planas con `ConstraintLayout`.
  * Configuración de opciones de teclado (`imeOptions`) en formularios para mejorar la usabilidad.
* **Dificultad aparecida:** 
  * Anidamiento excesivo de LinearLayouts que afectaba el árbol de componentes.
* **Cómo se resolvió:** 
  * Se estructuraron restricciones relativas (*constraints*) limpias en cada vista, eliminando sobrecostos de renderizado y asegurando estándares profesionales.
