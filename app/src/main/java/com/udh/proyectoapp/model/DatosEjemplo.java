package com.udh.proyectoapp.model;

import java.util.ArrayList;
import java.util.List;

// Fuente de datos simulada en memoria para el funcionamiento offline del Hito 1 y Hito 2
public final class DatosEjemplo {

    // Categorías oficiales de la comunidad
    public static final String CAT_HERRAMIENTAS = "Herramientas";
    public static final String CAT_HOGAR = "Hogar";
    public static final String CAT_DEPORTES = "Deportes y camping";
    public static final String CAT_LIBROS = "Libros";
    public static final String CAT_BEBES = "Bebés y niños";
    public static final String CAT_SERVICIOS = "Servicios";

    private static final List<Publicacion> PUBLICACIONES = new ArrayList<>();
    private static final Usuario USUARIO_ACTUAL = new Usuario(
            "Vecino Demo", "vecino.demo@correo.com", "Paucarbamba",
            "Me gusta ayudar con herramientas y libros.", 4.7, 12, true);

    static {
        PUBLICACIONES.add(new Publicacion("P001", "Taladro percutor 600 W",
                "Taladro con juego de brocas para concreto y madera. Ideal para colgar cuadros o repisas.",
                CAT_HERRAMIENTAS, Modalidad.PRESTAMO, "Buen estado",
                EstadoPublicacion.DISPONIBLE, "Carlos Ramírez", 4.8, 250, 3));
        PUBLICACIONES.add(new Publicacion("P002", "Escalera de aluminio 6 peldaños",
                "Escalera plegable que soporta hasta 120 kg. Se entrega limpia y revisada.",
                CAT_HERRAMIENTAS, Modalidad.PRESTAMO, "Como nuevo",
                EstadoPublicacion.RESERVADO, "Lucía Torres", 4.6, 400, 2));
        PUBLICACIONES.add(new Publicacion("P003", "Carpa para 4 personas",
                "Carpa impermeable con estacas y bolsa de transporte. Perfecta para un fin de semana de campamento.",
                CAT_DEPORTES, Modalidad.PRESTAMO, "Buen estado",
                EstadoPublicacion.DISPONIBLE, "Jorge Espinoza", 4.9, 700, 5));
        PUBLICACIONES.add(new Publicacion("P004", "Coche de bebé plegable",
                "Coche liviano con capota y canasta. Mi hija ya creció y quiero que lo aproveche otra familia.",
                CAT_BEBES, Modalidad.DONACION, "Usado",
                EstadoPublicacion.DISPONIBLE, "María Huamán", 5.0, 150, 0));
        PUBLICACIONES.add(new Publicacion("P005", "Libros de Cálculo I y II",
                "Libros universitarios en buen estado. Los cambio por libros de física o programación.",
                CAT_LIBROS, Modalidad.INTERCAMBIO, "Buen estado",
                EstadoPublicacion.DISPONIBLE, "Ana Céspedes", 4.5, 900, 0));
        PUBLICACIONES.add(new Publicacion("P006", "Clases de guitarra",
                "Clases para principiantes los sábados por la tarde. Las intercambio por clases de inglés.",
                CAT_SERVICIOS, Modalidad.INTERCAMBIO, "No aplica",
                EstadoPublicacion.DISPONIBLE, "Diego Villanueva", 4.7, 550, 0));
        PUBLICACIONES.add(new Publicacion("P007", "Licuadora de 1.5 L",
                "Licuadora de vaso de vidrio con tres velocidades. Ideal para una reunión familiar.",
                CAT_HOGAR, Modalidad.PRESTAMO, "Buen estado",
                EstadoPublicacion.PRESTADO, "Rosa Albornoz", 4.3, 1200, 2));
        PUBLICACIONES.add(new Publicacion("P008", "Bicicleta infantil aro 16",
                "Bicicleta con rueditas de apoyo. Necesita inflar las llantas, por lo demás funciona bien.",
                CAT_BEBES, Modalidad.DONACION, "Usado",
                EstadoPublicacion.DISPONIBLE, "Pedro Malpartida", 4.4, 1500, 0));
    }

    private DatosEjemplo() { }

    // Retorna una nueva lista con copias de las publicaciones de ejemplo
    public static List<Publicacion> obtenerPublicaciones() {
        return new ArrayList<>(PUBLICACIONES);
    }

    // Filtra las publicaciones por categoría seleccionada o retorna todas si es null
    public static List<Publicacion> filtrarPorCategoria(String categoria) {
        if (categoria == null) {
            return obtenerPublicaciones();
        }
        List<Publicacion> resultado = new ArrayList<>();
        for (Publicacion p : PUBLICACIONES) {
            if (p.getCategoria().equalsIgnoreCase(categoria)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    // Retorna el objeto del usuario actualmente conectado
    public static Usuario obtenerUsuarioActual() {
        return USUARIO_ACTUAL;
    }
}
