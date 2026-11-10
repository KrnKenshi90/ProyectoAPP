# VeciShare - Proyecto de Curso (Hito 1)

**Desarrollo de Aplicaciones Móviles** · Universidad de Huánuco  
**Modalidad:** Individual  

---

## 1. Descripción del Proyecto
**VeciShare** es una aplicación móvil Android diseñada para conectar a los vecinos de una misma comunidad o barrio, facilitando el préstamo, intercambio y donación de objetos (herramientas, libros, artículos del hogar, deportes, etc.) y servicios comunitarios de forma colaborativa y segura.

---

## 2. Requisitos Técnicos Implementados (Hito 1)
* **R1 (Activities):** 5 Activities funcionales relacionadas con el tema y declaradas en el `AndroidManifest.xml` (`LoginActivity`, `RegistroActivity`, `MainActivity`, `DetallePublicacionActivity`, `PublicarActivity`, `PerfilActivity`).
* **R2 (Formularios):** 2 formularios completos con validación de campos vacíos y más de 4 controles distintos (`RegistroActivity` y `PublicarActivity`).
* **R3 (RecyclerView):** Listado dinámico de publicaciones con Adapter, ViewHolder y layout XML propio (`item_publicacion.xml`), conectado a una pantalla de detalle (`DetallePublicacionActivity`).
* **R4 (Navegación):** Intents explícitos, paso de datos con `putExtra`, botón "Atrás" funcional y menú de opciones (`res/menu/menu_principal.xml`) para navegar entre pantallas.
* **R5 (Arquitectura MVC):** Organización limpia en paquetes `model`, `view` y `controller`.
* **R6 (Diseño y Recursos):** Textos centralizados en `strings.xml`, colores y temas coherentes con Material 3.

---

## 3. Estructura del Repositorio
```text
ProyectoAPP/
├── app/                      (Código fuente Android)
├── evidencias/
│   └── capturas/             (Capturas de pantalla de la aplicación)
├── BITACORA.md               (Registro de avances, dificultades y soluciones)
└── README.md                 (Documentación principal del proyecto)
```

---

## 4. Evidencias y Capturas de Pantalla
Las capturas de pantalla de la aplicación se encuentran almacenadas en la carpeta [evidencias/capturas/](evidencias/capturas/):

* `01_login.png`: Pantalla de inicio de sesión.
* `02_registro.png`: Formulario de registro de nuevo vecino.
* `03_principal.png`: Pantalla principal con RecyclerView y filtro por categoría.
* `04_menu.png`: Menú desplegable de opciones.
* `05_detalle.png`: Pantalla de detalle de una publicación.
* `06_publicar.png`: Formulario para crear una nueva publicación.
* `07_perfil.png`: Pantalla de perfil de usuario.

---

## 5. Bitácora de Desarrollo
El registro detallado del proceso de construcción, dificultades encontradas y soluciones aplicadas se encuentra en el archivo [BITACORA.md](BITACORA.md).
