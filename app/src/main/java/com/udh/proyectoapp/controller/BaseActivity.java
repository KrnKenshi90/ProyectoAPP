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

// Clase base abstracta que centraliza utilidades comunes para todas las Activities del proyecto (Arquitectura MVC)
public abstract class BaseActivity extends AppCompatActivity {

    // Habilita y muestra la flecha de navegación "Atrás" en la barra superior (ActionBar)
    protected void habilitarBotonAtras() {
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }
    }

    // Maneja la acción al presionar la flecha "Atrás" en la barra superior
    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }

    // Muestra un mensaje flotante rápido (Toast) en pantalla
    protected void mostrarMensaje(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }

    // Extrae el texto limpio y sin espacios de un campo de texto (TextInputEditText)
    protected String texto(TextInputEditText campo) {
        return campo.getText() == null ? "" : campo.getText().toString().trim();
    }

    // Valida que un campo de texto no esté vacío, mostrando error visual si corresponde
    protected boolean validarObligatorio(TextInputLayout contenedor, String valor) {
        if (valor.isEmpty()) {
            contenedor.setError(getString(R.string.error_campo_obligatorio));
            return false;
        }
        contenedor.setError(null);
        return true;
    }

    // Valida que el texto ingresado corresponda a un formato de correo electrónico válido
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

    // Valida que se haya seleccionado una opción válida en el Spinner (posición > 0)
    protected boolean validarSeleccion(Spinner spinner, TextView tvError) {
        boolean valido = spinner.getSelectedItemPosition() > 0;
        tvError.setVisibility(valido ? View.GONE : View.VISIBLE);
        return valido;
    }

    // Configura un Spinner con un arreglo de recursos de strings y un diseño desplegable estándar
    protected void configurarSpinner(Spinner spinner, @ArrayRes int arregloRes) {
        ArrayAdapter<CharSequence> adaptador = ArrayAdapter.createFromResource(
                this, arregloRes, android.R.layout.simple_spinner_item);
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adaptador);
    }
}
