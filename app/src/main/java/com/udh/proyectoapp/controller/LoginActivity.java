package com.udh.proyectoapp.controller;

import android.content.Intent;
import android.os.Bundle;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.udh.proyectoapp.R;

// Pantalla de inicio de sesión
public class LoginActivity extends BaseActivity {

    public static final String EXTRA_CORREO = "com.udh.proyectoapp.EXTRA_CORREO";

    private TextInputLayout tilCorreoLogin;
    private TextInputLayout tilContrasenaLogin;
    private TextInputEditText etCorreoLogin;
    private TextInputEditText etContrasenaLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        tilCorreoLogin = findViewById(R.id.tilCorreoLogin);
        tilContrasenaLogin = findViewById(R.id.tilContrasenaLogin);
        etCorreoLogin = findViewById(R.id.etCorreoLogin);
        etContrasenaLogin = findViewById(R.id.etContrasenaLogin);
        MaterialButton btnIngresar = findViewById(R.id.btnIngresar);
        MaterialButton btnIrRegistro = findViewById(R.id.btnIrRegistro);

        btnIngresar.setOnClickListener(v -> iniciarSesion());
        // Intent explícito hacia el formulario de registro
        btnIrRegistro.setOnClickListener(v ->
                startActivity(new Intent(this, RegistroActivity.class)));
    }

    private void iniciarSesion() {
        String correo = texto(etCorreoLogin);
        String contrasena = texto(etContrasenaLogin);

        boolean correoValido = validarCorreo(tilCorreoLogin, correo);
        boolean contrasenaValida = validarObligatorio(tilContrasenaLogin, contrasena);

        if (!correoValido || !contrasenaValida) {
            return;
        }

        // Flujo con putExtra: se envía el correo a la pantalla principal
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra(EXTRA_CORREO, correo);
        startActivity(intent);
        finish(); // Atrás desde la lista no debe volver al login
    }
}
