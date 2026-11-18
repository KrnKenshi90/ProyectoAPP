package com.udh.proyectoapp.controller;

import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.udh.proyectoapp.R;
import com.udh.proyectoapp.model.BDProyecto;
import com.udh.proyectoapp.model.EstadoPublicacion;
import com.udh.proyectoapp.model.Modalidad;
import com.udh.proyectoapp.model.Publicacion;

// Formulario: publicar un nuevo artículo o servicio
// Aplica validaciones de reglas de negocio centralizadas en el modelo y persistencia en SQLite
public class PublicarActivity extends BaseActivity {

    private TextInputLayout tilTituloPub, tilDescripcionPub, tilConservacionPub;
    private TextInputEditText etTituloPub, etDescripcionPub, etConservacionPub;
    private Spinner spCategoriaPub;
    private TextView tvErrorCategoriaPub;
    private RadioGroup rgModalidadPub;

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
        rgModalidadPub = findViewById(R.id.rgModalidadPub);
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

        String categoria = spCategoriaPub.getSelectedItem().toString();
        Modalidad modalidad = Modalidad.PRESTAMO;
        int selectedId = rgModalidadPub.getCheckedRadioButtonId();
        if (selectedId == R.id.rbIntercambioPub) {
            modalidad = Modalidad.INTERCAMBIO;
        } else if (selectedId == R.id.rbDonacionPub) {
            modalidad = Modalidad.DONACION;
        }

        String id = "P" + System.currentTimeMillis();
        Publicacion nuevaPublicacion = new Publicacion(
                id,
                titulo,
                descripcion,
                categoria,
                modalidad,
                conservacion,
                EstadoPublicacion.DISPONIBLE,
                "Vecino Demo",
                4.8,
                150,
                3
        );

        // Validación centralizada de reglas de negocio en el modelo antes de persistir
        if (!nuevaPublicacion.esValida() || !nuevaPublicacion.cumpleReglaModalidad()) {
            mostrarMensaje("La publicación infringe las reglas de negocio de la comunidad.");
            return;
        }

        // Guardado permanente en la base de datos SQLite (Hito 3)
        BDProyecto db = new BDProyecto(this);
        boolean guardado = db.insertarPublicacion(nuevaPublicacion);

        if (guardado) {
            mostrarMensaje(getString(R.string.msg_publicacion_creada, titulo));
            finish();
        } else {
            mostrarMensaje("Error al guardar la publicación en la base de datos.");
        }
    }
}
