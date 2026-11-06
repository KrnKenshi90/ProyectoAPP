package com.udh.proyectoapp.view;

import android.content.Context;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;

import com.udh.proyectoapp.R;
import com.udh.proyectoapp.model.EstadoPublicacion;
import com.udh.proyectoapp.model.Modalidad;

// Traduce los valores del modelo (enums) a textos, colores y fondos de la vista.
// Así el modelo no depende de los recursos de Android.
public final class EtiquetasUi {

    private EtiquetasUi() { }

    public static String modalidad(Context context, Modalidad modalidad) {
        switch (modalidad) {
            case PRESTAMO:
                return context.getString(R.string.modalidad_prestamo);
            case INTERCAMBIO:
                return context.getString(R.string.modalidad_intercambio);
            default:
                return context.getString(R.string.modalidad_donacion);
        }
    }

    @DrawableRes
    public static int fondoModalidad(Modalidad modalidad) {
        switch (modalidad) {
            case PRESTAMO:
                return R.drawable.bg_chip_prestamo;
            case INTERCAMBIO:
                return R.drawable.bg_chip_intercambio;
            default:
                return R.drawable.bg_chip_donacion;
        }
    }

    public static String estado(Context context, EstadoPublicacion estado) {
        switch (estado) {
            case DISPONIBLE:
                return context.getString(R.string.estado_disponible);
            case RESERVADO:
                return context.getString(R.string.estado_reservado);
            case PRESTADO:
                return context.getString(R.string.estado_prestado);
            default:
                return context.getString(R.string.estado_pausada);
        }
    }

    @ColorRes
    public static int colorEstado(EstadoPublicacion estado) {
        switch (estado) {
            case DISPONIBLE:
                return R.color.estado_disponible;
            case RESERVADO:
                return R.color.estado_reservado;
            case PRESTADO:
                return R.color.estado_prestado;
            default:
                return R.color.texto_secundario;
        }
    }

    // Primera letra del título, usada como "avatar" mientras no hay fotos.
    public static String inicial(String texto) {
        if (texto == null || texto.isEmpty()) {
            return "?";
        }
        return texto.substring(0, 1).toUpperCase();
    }
}
