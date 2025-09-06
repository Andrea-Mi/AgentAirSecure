package com.example.airsecureagent.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "airsecure_agent.db";
    private static final int DATABASE_VERSION = 2; // Incrementar versión para nuevos campos

    // Tabla pasajeros
    public static final String TABLE_PASAJEROS = "pasajeros";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NOMBRE_PASAJERO = "nombre_pasajero";
    public static final String COLUMN_NUMERO_PASAPORTE = "numero_pasaporte";
    public static final String COLUMN_TIPO_DATO = "tipo_dato";
    public static final String COLUMN_PAIS_ORIGEN = "pais_origen";
    public static final String COLUMN_TIEMPO_RESPUESTA = "tiempo_respuesta";
    public static final String COLUMN_RESULTADO = "resultado";
    public static final String COLUMN_FECHA_REGISTRO = "fecha_registro";

    // SQL para crear la tabla actualizada
    private static final String CREATE_TABLE_PASAJEROS =
        "CREATE TABLE " + TABLE_PASAJEROS + " (" +
        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
        COLUMN_NOMBRE_PASAJERO + " TEXT NOT NULL, " +
        COLUMN_NUMERO_PASAPORTE + " TEXT NOT NULL, " +
        COLUMN_TIPO_DATO + " TEXT NOT NULL, " +
        COLUMN_PAIS_ORIGEN + " TEXT NOT NULL, " +
        COLUMN_TIEMPO_RESPUESTA + " REAL, " +
        COLUMN_RESULTADO + " TEXT NOT NULL, " +
        COLUMN_FECHA_REGISTRO + " DATETIME DEFAULT CURRENT_TIMESTAMP" +
        ")";

    private static DatabaseHelper instance;

    // Singleton pattern
    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_PASAJEROS);

        // Insertar datos de prueba actualizados
        insertSampleData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Agregar nuevas columnas a la tabla existente
            db.execSQL("ALTER TABLE " + TABLE_PASAJEROS + " ADD COLUMN " + COLUMN_NOMBRE_PASAJERO + " TEXT DEFAULT 'Pasajero Anónimo'");
            db.execSQL("ALTER TABLE " + TABLE_PASAJEROS + " ADD COLUMN " + COLUMN_NUMERO_PASAPORTE + " TEXT DEFAULT 'N/A'");
        }
    }

    // Método para insertar datos de prueba actualizados
    private void insertSampleData(SQLiteDatabase db) {
        String[] sampleData = {
            "INSERT INTO " + TABLE_PASAJEROS + " (" +
            COLUMN_NOMBRE_PASAJERO + ", " + COLUMN_NUMERO_PASAPORTE + ", " + COLUMN_TIPO_DATO + ", " + COLUMN_PAIS_ORIGEN +
            ", " + COLUMN_TIEMPO_RESPUESTA + ", " + COLUMN_RESULTADO + ", " + COLUMN_FECHA_REGISTRO + ") VALUES " +
            "('María García López', 'ESP123456789', 'Huella', 'España', 3.2, 'Éxito', '2025-01-05 10:30:00')",

            "INSERT INTO " + TABLE_PASAJEROS + " (" +
            COLUMN_NOMBRE_PASAJERO + ", " + COLUMN_NUMERO_PASAPORTE + ", " + COLUMN_TIPO_DATO + ", " + COLUMN_PAIS_ORIGEN +
            ", " + COLUMN_TIEMPO_RESPUESTA + ", " + COLUMN_RESULTADO + ", " + COLUMN_FECHA_REGISTRO + ") VALUES " +
            "('Carlos Rodríguez Mendez', 'MEX987654321', 'Iris', 'México', 9.1, 'Timeout', '2025-01-05 11:15:00')",

            "INSERT INTO " + TABLE_PASAJEROS + " (" +
            COLUMN_NOMBRE_PASAJERO + ", " + COLUMN_NUMERO_PASAPORTE + ", " + COLUMN_TIPO_DATO + ", " + COLUMN_PAIS_ORIGEN +
            ", " + COLUMN_TIEMPO_RESPUESTA + ", " + COLUMN_RESULTADO + ", " + COLUMN_FECHA_REGISTRO + ") VALUES " +
            "('John Michael Smith', 'USA456789123', 'Pasaporte', 'Estados Unidos', 2.8, 'Éxito', '2025-01-05 12:00:00')",

            "INSERT INTO " + TABLE_PASAJEROS + " (" +
            COLUMN_NOMBRE_PASAJERO + ", " + COLUMN_NUMERO_PASAPORTE + ", " + COLUMN_TIPO_DATO + ", " + COLUMN_PAIS_ORIGEN +
            ", " + COLUMN_TIEMPO_RESPUESTA + ", " + COLUMN_RESULTADO + ", " + COLUMN_FECHA_REGISTRO + ") VALUES " +
            "('Ana Isabel Morales', 'GTM789123456', 'Huella', 'Guatemala', 8.5, 'Error', '2025-01-05 12:45:00')",

            "INSERT INTO " + TABLE_PASAJEROS + " (" +
            COLUMN_NOMBRE_PASAJERO + ", " + COLUMN_NUMERO_PASAPORTE + ", " + COLUMN_TIPO_DATO + ", " + COLUMN_PAIS_ORIGEN +
            ", " + COLUMN_TIEMPO_RESPUESTA + ", " + COLUMN_RESULTADO + ", " + COLUMN_FECHA_REGISTRO + ") VALUES " +
            "('Pedro Silva Santos', 'BRA321654987', 'Iris', 'Brasil', 4.1, 'Éxito', '2025-01-05 13:20:00')"
        };

        for (String sql : sampleData) {
            db.execSQL(sql);
        }
    }
}
