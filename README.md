# VeciShare - Proyecto de Curso (Hito 1 y Hito 2)

**Desarrollo de Aplicaciones Móviles** · Universidad de Huánuco  
**Modalidad:** Individual  

---

## 1. Descripción del Proyecto
**VeciShare** es una aplicación móvil Android desarrollada en Java con Android Studio, diseñada para conectar a los vecinos de una misma comunidad o barrio, facilitando el préstamo, intercambio y donación de objetos (herramientas, libros, artículos del hogar, deportes, etc.) y servicios comunitarios de forma colaborativa y segura.

---

## 2. Requisitos Técnicos Implementados
* **R1 (Activities):** 5 Activities funcionales relacionadas con el tema y declaradas en el `AndroidManifest.xml` (`LoginActivity`, `RegistroActivity`, `MainActivity`, `DetallePublicacionActivity`, `PublicarActivity`, `PerfilActivity`).
* **R2 (Formularios):** 2 formularios completos con validación de campos vacíos y más de 4 controles distintos (`RegistroActivity` y `PublicarActivity`).
* **R3 (RecyclerView):** Listado dinámico de publicaciones con Adapter, ViewHolder y layout XML propio (`item_publicacion.xml`), conectado a una pantalla de detalle (`DetallePublicacionActivity`).
* **R4 (Navegación):** Intents explícitos, paso de datos con `putExtra`, botón "Atrás" funcional y menú de opciones (`res/menu/menu_principal.xml`) para navegar entre pantallas.
* **R5 (Arquitectura MVC):** Rigurosa separación en paquetes `model`, `view` y `controller`.
* **R6 (Diseño y Recursos):** Textos centralizados en `strings.xml`, colores y temas coherentes con Material Components 3.

---

## 3. Especificaciones Técnicas y Ejecución
* **Lenguaje:** Java 17+
* **SDK Mínimo:** API 26 (Android 8.0)
* **SDK Objetivo / Compilación:** API 34+
* **Instrucciones de Ejecución:**
  1. Clonar el repositorio y abrir el proyecto en **Android Studio**.
  2. Sincronizar Gradle (`Sync Project with Gradle Files`).
  3. Ejecutar la aplicación en un emulador o dispositivo físico con Android 8.0 o superior.

---

## 4. Estructura del Repositorio
```text
ProyectoAPP/
├── app/                      (Código fuente Android - Arquitectura MVC)
├── evidencias/
│   └── capturas/             (Capturas de pantalla de la aplicación)
├── PLAN_DE_AVANCE.docx       (Plan de avance y ponderación de módulos - Hito 2)
├── BITACORA.docx             (Bitácora semanal de desarrollo en Word)
├── BITACORA.md               (Registro de avances en Markdown)
└── README.md                 (Documentación principal del proyecto)
```

---

## 5. Evidencias y Capturas de Pantalla
Las capturas de pantalla de los módulos terminados se encuentran en [evidencias/capturas/](evidencias/capturas/):
* `01_login.png`: Autenticación de usuarios.
* `02_registro.png`: Formulario de registro de vecinos.
* `03_principal.png`: RecyclerView y filtros por categoría.
* `04_menu.png`: Menú de opciones desplegado.
* `05_detalle.png`: Detalle de una publicación.
* `06_publicar.png`: Formulario de nueva publicación.
* `07_perfil.png`: Pantalla de perfil de usuario.

---

## 6. Bitácora de Desarrollo y Plan de Avance
* El detalle diario del trabajo se encuentra registrado en [BITACORA.md](BITACORA.md) y [BITACORA.docx](BITACORA.docx).
* El cálculo del porcentaje de avance superior al 30% se detalla en [PLAN_DE_AVANCE.docx](PLAN_DE_AVANCE.docx).
