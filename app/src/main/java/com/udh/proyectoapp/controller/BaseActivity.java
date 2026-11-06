package com.udh.proyectoapp.controller;

import android.util.Patterns;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.ArrayRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.udh.proyectoapp.R;

// Activity base con utilidades comunes:botón Atrás en la barra, validaciones y configuración de Spinners
public abstract class BaseActivity extends AppCompatActivity {

    // Muestra la flecha "Atrás" en la ActionBar.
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

    // La posición 0 de los Spinners es el texto "Selecciona…"
    protected boolean validarSeleccion(Spinner spinner, TextView tvError) {
        boolean valido = spinner.getSelectedItemPosition() > 0;
        tvError.setVisibility(valido ? View.GONE : View.VISIBLE);
        return valido;
    }

    protected void configurarSpinner(Spinner spinner, @ArrayRes int arregloRes) {
        ArrayAdapter<CharSequence> adaptador = ArrayAdapter.createFromResource(
                this, arregloRes, android.R.layout.simple_spinner_item);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adaptador);
    }
}
