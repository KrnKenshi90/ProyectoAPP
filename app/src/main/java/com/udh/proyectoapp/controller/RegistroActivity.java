package com.udh.proyectoapp.controller;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.widget.SwitchCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.udh.proyectoapp.R;

// Formulario 1: registro de un nuevo vecino en la comunidad (RF1 / CU1)
// Controla los inputs, validaciones de campos obligatorios, contraseñas y selección de barrio
public class RegistroActivity extends BaseActivity {

    private static final int LONGITUD_MINIMA_CONTRASENA = 6;

    private TextInputLayout tilNombre, tilCorreo, tilContrasena, tilConfirmarContrasena, tilDireccion;
    private TextInputEditText etNombre, etCorreo, etContrasena, etConfirmarContrasena, etDireccion;
    private Spinner spBarrio;
    private TextView tvErrorBarrio;
    private SwitchCompat swNotificaciones;
    private CheckBox cbTerminos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);
        habilitarBotonAtras();

        inicializarVistas();
    }

    // Vincula las vistas del layout con los objetos de la Activity
    private void inicializarVistas() {
        tilNombre = findViewById(R.id.tilNombre);
        tilCorreo = findViewById(R.id.tilCorreo);
        tilContrasena = findViewById(R.id.tilContrasena);
        tilConfirmarContrasena = findViewById(R.id.tilConfirmarContrasena);
        tilDireccion = findViewById(R.id.tilDireccion);
        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etContrasena = findViewById(R.id.etContrasena);
        etConfirmarContrasena = findViewById(R.id.etConfirmarContrasena);
        etDireccion = findViewById(R.id.etDireccion);
        spBarrio = findViewById(R.id.spBarrio);
        tvErrorBarrio = findViewById(R.id.tvErrorBarrio);
        swNotificaciones = findViewById(R.id.swNotificaciones);
        cbTerminos = findViewById(R.id.cbTerminos);
        MaterialButton btnRegistrar = findViewById(R.id.btnRegistrar);

        configurarSpinner(spBarrio, R.array.barrios);
        btnRegistrar.setOnClickListener(v -> registrar());
    }

    // Ejecuta las validaciones del formulario de registro y procesa el alta simulada
    private void registrar() {
        String nombre = texto(etNombre);
        String correo = texto(etCorreo);
        String contrasena = texto(etContrasena);
        String confirmar = texto(etConfirmarContrasena);
        String direccion = texto(etDireccion);

        boolean vNombre = validarObligatorio(tilNombre, nombre);
        boolean vCorreo = validarCorreo(tilCorreo, correo);
        boolean vContrasena = validarContrasena(contrasena, confirmar);
        boolean vDireccion = validarObligatorio(tilDireccion, direccion);
        boolean vBarrio = validarSeleccion(spBarrio, tvErrorBarrio);

        boolean valido = vNombre && vCorreo && vContrasena && vDireccion && vBarrio;

        if (!valido) {
            mostrarMensaje(getString(R.string.error_revisa_formulario));
            return;
        }

        if (!cbTerminos.isChecked()) {
            mostrarMensaje(getString(R.string.error_aceptar_terminos));
            return;
        }

        String barrio = spBarrio.getSelectedItem().toString();
        String avisos = swNotificaciones.isChecked() ?
                getString(R.string.notificaciones_activadas) :
                getString(R.string.notificaciones_desactivadas);

        mostrarMensaje(getString(R.string.msg_registro_ok, nombre, barrio, avisos));
        finish();
    }

    // Valida las reglas específicas de la contraseña y su confirmación
    private boolean validarContrasena(String contrasena, String confirmar) {
        boolean valido = true;

        if (contrasena.isEmpty()) {
            tilContrasena.setError(getString(R.string.error_campo_obligatorio));
            valido = false;
        } else if (contrasena.length() < LONGITUD_MINIMA_CONTRASENA) {
            tilContrasena.setError(getString(R.string.error_contrasena_corta, LONGITUD_MINIMA_CONTRASENA));
            valido = false;
        } else {
            tilContrasena.setError(null);
        }

        if (confirmar.isEmpty()) {
            tilConfirmarContrasena.setError(getString(R.string.error_campo_obligatorio));
            valido = false;
        } else if (!confirmar.equals(contrasena)) {
            tilConfirmarContrasena.setError(getString(R.string.error_contrasenas_distintas));
            valido = false;
        } else {
            tilConfirmarContrasena.setError(null);
        }

        return valido;
    }
}
