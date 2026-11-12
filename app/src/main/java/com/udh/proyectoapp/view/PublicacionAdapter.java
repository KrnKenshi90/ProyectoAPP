package com.udh.proyectoapp.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.proyectoapp.R;
import com.udh.proyectoapp.model.Publicacion;

import java.util.ArrayList;
import java.util.List;

// Adaptador personalizado para gestionar y mostrar la lista de publicaciones en el RecyclerView
public class PublicacionAdapter
        extends RecyclerView.Adapter<PublicacionAdapter.PublicacionViewHolder> {

    // Interfaz de callback para notificar al controlador cuando el usuario pulsa una fila
    public interface OnPublicacionClickListener {
        void onPublicacionClick(Publicacion publicacion);
    }

    private final List<Publicacion> listaPublicaciones;
    private final OnPublicacionClickListener listener;

    // Constructor que recibe la lista inicial de publicaciones y el listener de clics
    public PublicacionAdapter(List<Publicacion> listaPublicaciones,
                              OnPublicacionClickListener listener) {
        this.listaPublicaciones = new ArrayList<>(listaPublicaciones);
        this.listener = listener;
    }

    // Actualiza los elementos del adaptador y refresca la vista del RecyclerView
    @SuppressLint("NotifyDataSetChanged")
    public void actualizarLista(List<Publicacion> nuevaLista) {
        listaPublicaciones.clear();
        listaPublicaciones.addAll(nuevaLista);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PublicacionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_publicacion, parent, false);
        return new PublicacionViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull PublicacionViewHolder holder, int position) {
        Publicacion publicacion = listaPublicaciones.get(position);
        holder.enlazar(publicacion);
        holder.itemView.setOnClickListener(v -> listener.onPublicacionClick(publicacion));
    }

    @Override
    public int getItemCount() {
        return listaPublicaciones.size();
    }

    // ViewHolder encargado de almacenar y reciclar las referencias de las vistas de cada fila
    public static class PublicacionViewHolder extends RecyclerView.ViewHolder {

        private final TextView tvInicial;
        private final TextView tvTitulo;
        private final TextView tvCategoriaDistancia;
        private final TextView tvPropietario;
        private final TextView tvModalidad;
        private final TextView tvEstado;
        private final TextView tvReputacion;

        public PublicacionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInicial = itemView.findViewById(R.id.tvInicial);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvCategoriaDistancia = itemView.findViewById(R.id.tvCategoriaDistancia);
            tvPropietario = itemView.findViewById(R.id.tvPropietario);
            tvModalidad = itemView.findViewById(R.id.tvModalidad);
            tvEstado = itemView.findViewById(R.id.tvEstado);
            tvReputacion = itemView.findViewById(R.id.tvReputacion);
        }

        // Asocia los datos de la publicacion con los componentes visuales de la fila
        void enlazar(Publicacion p) {
            Context ctx = itemView.getContext();
            tvInicial.setText(EtiquetasUi.inicial(p.getTitulo()));
            tvTitulo.setText(p.getTitulo());
            tvCategoriaDistancia.setText(ctx.getString(R.string.formato_categoria_distancia,
                    p.getCategoria(), p.getDistanciaMetros()));
            tvPropietario.setText(ctx.getString(R.string.formato_propietario, p.getPropietario()));
            tvModalidad.setText(EtiquetasUi.modalidad(ctx, p.getModalidad()));
            tvModalidad.setBackgroundResource(EtiquetasUi.fondoModalidad(p.getModalidad()));
            tvEstado.setText(EtiquetasUi.estado(ctx, p.getEstado()));
            tvEstado.setTextColor(ContextCompat.getColor(ctx, EtiquetasUi.colorEstado(p.getEstado())));
            tvReputacion.setText(ctx.getString(R.string.formato_reputacion,
                    p.getReputacionPropietario()));
        }
    }
}
