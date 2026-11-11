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

## Entrada 4: Refactorización, Control de Calidad y Optimización (Hito 2)
* **Fecha:** 05/11/2026
* **Qué se avanzó:** 
  * Refactorización y estandarización de atributos en layouts XML (`activity_registro.xml`, `item_publicacion.xml`, `activity_publicar.xml`).
  * Optimización de la estructura y modularización de métodos en controladores clave (`RegistroActivity`, `MainActivity`, `BaseActivity`).
  * Documentación interna de métodos y utilidades mediante comentarios de una sola línea siguiendo las normas del proyecto.
* **Dificultad aparecida:** 
  * Advertencias de métodos deprecados en la recepción de objetos serializables en Intents.
* **Cómo se resolvió:** 
  * Se aplicó la anotación `@SuppressWarnings("deprecation")` en `DetallePublicacionActivity` para garantizar un control de calidad limpio y sin warnings de compilación.
