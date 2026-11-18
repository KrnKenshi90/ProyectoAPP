package com.udh.proyectoapp.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.udh.proyectoapp.R;
import com.udh.proyectoapp.model.BDProyecto;
import com.udh.proyectoapp.model.DatosEjemplo;
import com.udh.proyectoapp.model.Publicacion;
import com.udh.proyectoapp.model.Usuario;
import com.udh.proyectoapp.view.PublicacionAdapter;

import java.util.ArrayList;
import java.util.List;

// Pantalla principal: lista de publicaciones del barrio en un RecyclerView (CU6),
// filtro por categoría (CU7) y menú de opciones para navegar.
public class MainActivity extends BaseActivity {

    private PublicacionAdapter adaptador;
    private TextView tvContadorResultados;
    private TextView tvSinResultados;
    private String correoUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarDatosUsuario();
        configurarVistas();
    }

    // Configura los datos iniciales del usuario y recupera el correo del Intent con validacion segura
    private void inicializarDatosUsuario() {
        Usuario usuario = DatosEjemplo.obtenerUsuarioActual();
        correoUsuario = getIntent() != null ? getIntent().getStringExtra(LoginActivity.EXTRA_CORREO) : null;
        if (correoUsuario == null || correoUsuario.trim().isEmpty()) {
            correoUsuario = usuario.getCorreo();
        }

        TextView tvBienvenida = findViewById(R.id.tvBienvenida);
        TextView tvBarrio = findViewById(R.id.tvBarrio);
        tvBienvenida.setText(getString(R.string.formato_bienvenida, correoUsuario));
        tvBarrio.setText(getString(R.string.formato_barrio, usuario.getBarrio()));
    }

    // Configura el RecyclerView, el Spinner de filtros y el botón flotante
    private void configurarVistas() {
        tvContadorResultados = findViewById(R.id.tvContadorResultados);
        tvSinResultados = findViewById(R.id.tvSinResultados);

        configurarRecyclerView();
        configurarFiltros();

        ExtendedFloatingActionButton fabPublicar = findViewById(R.id.fabPublicar);
        fabPublicar.setOnClickListener(v -> startActivity(new Intent(this, PublicarActivity.class)));
    }

    // Configura el administrador de diseño y el adaptador del RecyclerView cargando desde SQLite (BDProyecto)
    private void configurarRecyclerView() {
        RecyclerView rvPublicaciones = findViewById(R.id.rvPublicaciones);
        rvPublicaciones.setLayoutManager(new LinearLayoutManager(this));

        BDProyecto db = new BDProyecto(this);
        List<Publicacion> lista = db.obtenerTodas();
        if (lista.isEmpty()) {
            for (Publicacion p : DatosEjemplo.obtenerPublicaciones()) {
                db.insertarPublicacion(p);
            }
            lista = db.obtenerTodas();
        }

        adaptador = new PublicacionAdapter(lista, this::abrirDetalle);
        rvPublicaciones.setAdapter(adaptador);
    }

    // Configura el Spinner para filtrar publicaciones por categoría
    private void configurarFiltros() {
        Spinner spFiltroCategoria = findViewById(R.id.spFiltroCategoria);
        configurarSpinner(spFiltroCategoria, R.array.filtro_categorias);
        spFiltroCategoria.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String categoria = position == 0 ? null : parent.getItemAtPosition(position).toString();
                aplicarFiltro(categoria);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                aplicarFiltro(null);
            }
        });
    }

    // Filtra las publicaciones desde SQLite según la categoría seleccionada y actualiza vistas
    private void aplicarFiltro(String categoria) {
        BDProyecto db = new BDProyecto(this);
        List<Publicacion> todas = db.obtenerTodas();
        List<Publicacion> resultado = new ArrayList<>();
        if (categoria == null) {
            resultado = todas;
        } else {
            for (Publicacion p : todas) {
                if (p.getCategoria().equalsIgnoreCase(categoria)) {
                    resultado.add(p);
                }
            }
        }

        adaptador.actualizarLista(resultado);
        tvContadorResultados.setText(getResources().getQuantityString(
                R.plurals.resultados_encontrados, resultado.size(), resultado.size()));
        tvSinResultados.setVisibility(resultado.isEmpty() ? View.VISIBLE : View.GONE);
    }

    // Al pulsar un elemento de la lista se abre el detalle enviando sus datos
    private void abrirDetalle(Publicacion publicacion) {
        startActivity(DetallePublicacionActivity.crearIntent(this, publicacion));
    }

    // ---------- Menú de opciones (res/menu/menu_principal.xml) ----------

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_publicar) {
            startActivity(new Intent(this, PublicarActivity.class));
            return true;
        } else if (id == R.id.action_perfil) {
            Intent intent = new Intent(this, PerfilActivity.class);
            intent.putExtra(LoginActivity.EXTRA_CORREO, correoUsuario);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_cerrar_sesion) {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
