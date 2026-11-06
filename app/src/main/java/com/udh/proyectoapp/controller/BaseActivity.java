package com.udh.proyectoapp.controller;

import android.util.Patterns;
import android.widget.Toast;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.udh.proyectoapp.R;

/**
 * Activity base con utilidades comunes:
 * botón Atrás en la barra y validaciones de campos de texto.
 */
public abstract class BaseActivity extends AppCompatActivity {

    /** Muestra la flecha "Atrás" en la ActionBar. */
    protected void habilitarBotonAtras() {
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }

    protected void mostrarMensaje(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }

    protected String texto(TextInputEditText campo) {
        return campo.getText() == null ? "" : campo.getText().toString().trim();
    }

    protected boolean validarObligatorio(TextInputLayout contenedor, String valor) {
        if (valor.isEmpty()) {
            contenedor.setError(getString(R.string.error_campo_obligatorio));
            return false;
        }
        contenedor.setError(null);
        return true;
    }

    protected boolean validarCorreo(TextInputLayout contenedor, String correo) {
        if (!validarObligatorio(contenedor, correo)) {
            return false;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            contenedor.setError(getString(R.string.error_correo_invalido));
            return false;
        }
        return true;
    }
}
