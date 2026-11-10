package com.udh.proyectoapp.controller;

import android.os.Bundle;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.udh.proyectoapp.R;

// Formulario 2: publicar un nuevo artículo o servicio (RF2 / CU2)
// Controles: EditText (varios), Spinner, RadioGroup/RadioButton y Button
public class PublicarActivity extends BaseActivity {

    private TextInputLayout tilTituloPub, tilDescripcionPub, tilConservacionPub;
    private TextInputEditText etTituloPub, etDescripcionPub, etConservacionPub;
    private Spinner spCategoriaPub;
    private TextView tvErrorCategoriaPub;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_publicar);
        habilitarBotonAtras();

        tilTituloPub = findViewById(R.id.tilTituloPub);
        tilDescripcionPub = findViewById(R.id.tilDescripcionPub);
        tilConservacionPub = findViewById(R.id.tilConservacionPub);
        etTituloPub = findViewById(R.id.etTituloPub);
        etDescripcionPub = findViewById(R.id.etDescripcionPub);
        etConservacionPub = findViewById(R.id.etConservacionPub);
        spCategoriaPub = findViewById(R.id.spCategoriaPub);
        tvErrorCategoriaPub = findViewById(R.id.tvErrorCategoriaPub);
        MaterialButton btnGuardarPub = findViewById(R.id.btnGuardarPub);

        configurarSpinner(spCategoriaPub, R.array.filtro_categorias);
        btnGuardarPub.setOnClickListener(v -> guardarPublicacion());
    }

    private void guardarPublicacion() {
        String titulo = texto(etTituloPub);
        String descripcion = texto(etDescripcionPub);
        String conservacion = texto(etConservacionPub);

        boolean vTitulo = validarObligatorio(tilTituloPub, titulo);
        boolean vDescripcion = validarObligatorio(tilDescripcionPub, descripcion);
        boolean vConservacion = validarObligatorio(tilConservacionPub, conservacion);
        boolean vCategoria = validarSeleccion(spCategoriaPub, tvErrorCategoriaPub);

        if (!vTitulo || !vDescripcion || !vConservacion || !vCategoria) {
            mostrarMensaje(getString(R.string.error_revisa_formulario));
            return;
        }

        mostrarMensaje(getString(R.string.msg_publicacion_creada, titulo));
        finish();
    }
}
