package com.udh.proyectoapp.controller;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;
import com.udh.proyectoapp.R;
import com.udh.proyectoapp.model.Publicacion;
import com.udh.proyectoapp.view.EtiquetasUi;

// Pantalla de detalle de una publicación seleccionada desde la lista (RecyclerView)
public class DetallePublicacionActivity extends BaseActivity {

    public static final String EXTRA_PUBLICACION = "com.udh.proyectoapp.EXTRA_PUBLICACION";

    public static Intent crearIntent(Context context, Publicacion publicacion) {
        Intent intent = new Intent(context, DetallePublicacionActivity.class);
        intent.putExtra(EXTRA_PUBLICACION, publicacion);
        return intent;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_publicacion);
        habilitarBotonAtras();

        @SuppressWarnings("deprecation")
        Publicacion publicacion = (Publicacion) getIntent().getSerializableExtra(EXTRA_PUBLICACION);
        if (publicacion == null) {
            finish();
            return;
        }

        TextView tvInicial = findViewById(R.id.tvInicialDetalle);
        TextView tvTitulo = findViewById(R.id.tvTituloDetalle);
        TextView tvCategoriaDistancia = findViewById(R.id.tvCategoriaDistanciaDetalle);
        TextView tvModalidad = findViewById(R.id.tvModalidadDetalle);
        TextView tvEstado = findViewById(R.id.tvEstadoDetalle);
        TextView tvPropietario = findViewById(R.id.tvPropietarioDetalle);
        TextView tvReputacion = findViewById(R.id.tvReputacionDetalle);
        TextView tvDescripcion = findViewById(R.id.tvDescripcionDetalle);
        TextView tvConservacion = findViewById(R.id.tvConservacionDetalle);
        TextView tvDuracion = findViewById(R.id.tvDuracionDetalle);
        MaterialButton btnSolicitar = findViewById(R.id.btnSolicitarDetalle);

        tvInicial.setText(EtiquetasUi.inicial(publicacion.getTitulo()));
        tvTitulo.setText(publicacion.getTitulo());
        tvCategoriaDistancia.setText(getString(R.string.formato_categoria_distancia,
                publicacion.getCategoria(), publicacion.getDistanciaMetros()));

        tvModalidad.setText(EtiquetasUi.modalidad(this, publicacion.getModalidad()));
        tvModalidad.setBackgroundResource(EtiquetasUi.fondoModalidad(publicacion.getModalidad()));

        tvEstado.setText(EtiquetasUi.estado(this, publicacion.getEstado()));
        tvEstado.setTextColor(ContextCompat.getColor(this, EtiquetasUi.colorEstado(publicacion.getEstado())));

        tvPropietario.setText(getString(R.string.formato_propietario, publicacion.getPropietario()));
        tvReputacion.setText(getString(R.string.formato_reputacion, publicacion.getReputacionPropietario()));
        tvDescripcion.setText(publicacion.getDescripcion());
        tvConservacion.setText(getString(R.string.etiqueta_conservacion, publicacion.getEstadoConservacion()));

        if (publicacion.getDuracionMaxDias() > 0) {
            tvDuracion.setVisibility(View.VISIBLE);
            tvDuracion.setText(getString(R.string.etiqueta_duracion, publicacion.getDuracionMaxDias()));
        } else {
            tvDuracion.setVisibility(View.GONE);
        }

        btnSolicitar.setOnClickListener(v -> mostrarMensaje(
                getString(R.string.msg_solicitud_enviada, publicacion.getPropietario())));
    }
}
