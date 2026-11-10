package com.udh.proyectoapp.controller;

import android.os.Bundle;
import android.widget.TextView;

import com.udh.proyectoapp.R;
import com.udh.proyectoapp.model.DatosEjemplo;
import com.udh.proyectoapp.model.Usuario;
import com.udh.proyectoapp.view.EtiquetasUi;

// Pantalla de perfil de usuario
public class PerfilActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);
        habilitarBotonAtras();

        Usuario usuario = DatosEjemplo.obtenerUsuarioActual();
        String correoUsuario = getIntent().getStringExtra(LoginActivity.EXTRA_CORREO);
        if (correoUsuario == null) {
            correoUsuario = usuario.getCorreo();
        }

        TextView tvInicial = findViewById(R.id.tvInicialPerfil);
        TextView tvNombre = findViewById(R.id.tvNombrePerfil);
        TextView tvCorreo = findViewById(R.id.tvCorreoPerfil);
        TextView tvBarrio = findViewById(R.id.tvBarrioPerfil);
        TextView tvReputacion = findViewById(R.id.tvReputacionPerfil);
        TextView tvBiografia = findViewById(R.id.tvBiografiaPerfil);

        tvInicial.setText(EtiquetasUi.inicial(usuario.getNombre()));
        tvNombre.setText(usuario.getNombre());
        tvCorreo.setText(correoUsuario);
        tvBarrio.setText(getString(R.string.formato_barrio, usuario.getBarrio()));
        tvReputacion.setText(getString(R.string.formato_reputacion, usuario.getReputacion()));
        tvBiografia.setText(usuario.getDescripcion());
    }
}
