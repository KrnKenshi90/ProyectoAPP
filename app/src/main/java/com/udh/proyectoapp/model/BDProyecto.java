package com.udh.proyectoapp.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

// Gestor de la base de datos SQLite con operaciones CRUD completas para persistencia local (Hito 3)
public class BDProyecto extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "vecishare.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_PUBLICACIONES = "publicaciones";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITULO = "titulo";
    public static final String COLUMN_DESCRIPCION = "descripcion";
    public static final String COLUMN_CATEGORIA = "categoria";
    public static final String COLUMN_MODALIDAD = "modalidad";
    public static final String COLUMN_ESTADO_CONSERVACION = "estado_conservacion";
    public static final String COLUMN_ESTADO = "estado";
    public static final String COLUMN_PROPIETARIO = "propietario";
    public static final String COLUMN_REPUTACION = "reputacion";
    public static final String COLUMN_DISTANCIA = "distancia";
    public static final String COLUMN_DURACION = "duracion";

    public BDProyecto(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_PUBLICACIONES + " (" +
                COLUMN_ID + " TEXT PRIMARY KEY, " +
                COLUMN_TITULO + " TEXT NOT NULL, " +
                COLUMN_DESCRIPCION + " TEXT, " +
                COLUMN_CATEGORIA + " TEXT, " +
                COLUMN_MODALIDAD + " TEXT, " +
                COLUMN_ESTADO_CONSERVACION + " TEXT, " +
                COLUMN_ESTADO + " TEXT, " +
                COLUMN_PROPIETARIO + " TEXT, " +
                COLUMN_REPUTACION + " REAL, " +
                COLUMN_DISTANCIA + " INTEGER, " +
                COLUMN_DURACION + " INTEGER)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PUBLICACIONES);
        onCreate(db);
    }

    // CREATE (C): Inserta una nueva publicación en la base de datos
    public boolean insertarPublicacion(Publicacion p) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ID, p.getId());
        values.put(COLUMN_TITULO, p.getTitulo());
        values.put(COLUMN_DESCRIPCION, p.getDescripcion());
        values.put(COLUMN_CATEGORIA, p.getCategoria());
        values.put(COLUMN_MODALIDAD, p.getModalidad().name());
        values.put(COLUMN_ESTADO_CONSERVACION, p.getEstadoConservacion());
        values.put(COLUMN_ESTADO, p.getEstado().name());
        values.put(COLUMN_PROPIETARIO, p.getPropietario());
        values.put(COLUMN_REPUTACION, p.getReputacionPropietario());
        values.put(COLUMN_DISTANCIA, p.getDistanciaMetros());
        values.put(COLUMN_DURACION, p.getDuracionMaxDias());

        long result = db.insertWithOnConflict(TABLE_PUBLICACIONES, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        return result != -1;
    }

    // READ (R): Obtiene todas las publicaciones almacenadas en SQLite
    public List<Publicacion> obtenerTodas() {
        List<Publicacion> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PUBLICACIONES, null);

        if (cursor.moveToFirst()) {
            do {
                String id = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String titulo = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITULO));
                String descripcion = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPCION));
                String categoria = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORIA));
                Modalidad modalidad = Modalidad.valueOf(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MODALIDAD)));
                String estadoCons = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ESTADO_CONSERVACION));
                EstadoPublicacion estado = EstadoPublicacion.valueOf(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ESTADO)));
                String propietario = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PROPIETARIO));
                double reputacion = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_REPUTACION));
                int distancia = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DISTANCIA));
                int duracion = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DURACION));

                Publicacion p = new Publicacion(id, titulo, descripcion, categoria, modalidad, estadoCons, estado, propietario, reputacion, distancia, duracion);
                lista.add(p);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    // UPDATE (U): Actualiza una publicación existente en la base de datos
    public boolean actualizarPublicacion(Publicacion p) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITULO, p.getTitulo());
        values.put(COLUMN_DESCRIPCION, p.getDescripcion());
        values.put(COLUMN_CATEGORIA, p.getCategoria());
        values.put(COLUMN_MODALIDAD, p.getModalidad().name());
        values.put(COLUMN_ESTADO_CONSERVACION, p.getEstadoConservacion());
        values.put(COLUMN_ESTADO, p.getEstado().name());
        values.put(COLUMN_PROPIETARIO, p.getPropietario());
        values.put(COLUMN_REPUTACION, p.getReputacionPropietario());
        values.put(COLUMN_DISTANCIA, p.getDistanciaMetros());
        values.put(COLUMN_DURACION, p.getDuracionMaxDias());

        int rows = db.update(TABLE_PUBLICACIONES, values, COLUMN_ID + " = ?", new String[]{p.getId()});
        return rows > 0;
    }

    // DELETE (D): Elimina una publicación por su ID
    public boolean eliminarPublicacion(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_PUBLICACIONES, COLUMN_ID + " = ?", new String[]{id});
        return rows > 0;
    }
}
