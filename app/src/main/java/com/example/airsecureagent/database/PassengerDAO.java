package com.example.airsecureagent.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.airsecureagent.model.Passenger;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PassengerDAO extends SQLiteOpenHelper {

    // Database constants
    private static final String DATABASE_NAME = "airsecure.db";
    private static final int DATABASE_VERSION = 1;

    // Table constants
    private static final String TABLE_PASSENGERS = "passengers";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NOMBRE = "nombre";
    private static final String COLUMN_NUMERO_PASAPORTE = "numero_pasaporte";
    private static final String COLUMN_TIPO_DATO_BIOMETRICO = "tipo_dato_biometrico";
    private static final String COLUMN_PAIS_ORIGEN = "pais_origen";
    private static final String COLUMN_TIEMPO_RESPUESTA = "tiempo_respuesta";
    private static final String COLUMN_RESULTADO = "resultado";
    private static final String COLUMN_FECHA_REGISTRO = "fecha_registro";

    // SQL to create table
    private static final String CREATE_TABLE_PASSENGERS =
            "CREATE TABLE " + TABLE_PASSENGERS + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_NOMBRE + " TEXT NOT NULL, " +
            COLUMN_NUMERO_PASAPORTE + " TEXT NOT NULL, " +
            COLUMN_TIPO_DATO_BIOMETRICO + " TEXT NOT NULL, " +
            COLUMN_PAIS_ORIGEN + " TEXT NOT NULL, " +
            COLUMN_TIEMPO_RESPUESTA + " REAL NOT NULL, " +
            COLUMN_RESULTADO + " TEXT NOT NULL, " +
            COLUMN_FECHA_REGISTRO + " TEXT NOT NULL" +
            ")";

    public PassengerDAO(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_PASSENGERS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PASSENGERS);
        onCreate(db);
    }

    /**
     * Insert a new passenger into the database
     * @param passenger The passenger to insert
     * @return The ID of the inserted passenger, or -1 if failed
     */
    public long insertPassenger(Passenger passenger) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_NOMBRE, passenger.getNombre());
        values.put(COLUMN_NUMERO_PASAPORTE, passenger.getNumeroPasaporte());
        values.put(COLUMN_TIPO_DATO_BIOMETRICO, passenger.getTipoDatoBiometrico());
        values.put(COLUMN_PAIS_ORIGEN, passenger.getPaisOrigen());
        values.put(COLUMN_TIEMPO_RESPUESTA, passenger.getTiempoRespuesta());
        values.put(COLUMN_RESULTADO, passenger.getResultado());

        // Add current timestamp
        String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
        values.put(COLUMN_FECHA_REGISTRO, currentDate);

        long id = db.insert(TABLE_PASSENGERS, null, values);
        db.close();

        return id;
    }

    /**
     * Get all passengers from the database
     * @return List of all passengers
     */
    public List<Passenger> getAllPassengers() {
        List<Passenger> passengers = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PASSENGERS + " ORDER BY " + COLUMN_FECHA_REGISTRO + " DESC";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Passenger passenger = new Passenger();
                passenger.setId(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                passenger.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)));
                passenger.setNumeroPasaporte(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NUMERO_PASAPORTE)));
                passenger.setTipoDatoBiometrico(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIPO_DATO_BIOMETRICO)));
                passenger.setPaisOrigen(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PAIS_ORIGEN)));
                passenger.setTiempoRespuesta(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TIEMPO_RESPUESTA)));
                passenger.setResultado(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESULTADO)));
                passenger.setFechaRegistro(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA_REGISTRO)));

                passengers.add(passenger);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return passengers;
    }

    /**
     * Get a passenger by ID
     * @param id The passenger ID
     * @return The passenger or null if not found
     */
    public Passenger getPassengerById(long id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PASSENGERS, null, COLUMN_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);

        Passenger passenger = null;
        if (cursor != null && cursor.moveToFirst()) {
            passenger = new Passenger();
            passenger.setId(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            passenger.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)));
            passenger.setNumeroPasaporte(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NUMERO_PASAPORTE)));
            passenger.setTipoDatoBiometrico(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIPO_DATO_BIOMETRICO)));
            passenger.setPaisOrigen(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PAIS_ORIGEN)));
            passenger.setTiempoRespuesta(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TIEMPO_RESPUESTA)));
            passenger.setResultado(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESULTADO)));
            passenger.setFechaRegistro(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA_REGISTRO)));

            cursor.close();
        }

        db.close();
        return passenger;
    }

    /**
     * Update a passenger in the database
     * @param passenger The passenger to update
     * @return Number of rows affected
     */
    public int updatePassenger(Passenger passenger) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_NOMBRE, passenger.getNombre());
        values.put(COLUMN_NUMERO_PASAPORTE, passenger.getNumeroPasaporte());
        values.put(COLUMN_TIPO_DATO_BIOMETRICO, passenger.getTipoDatoBiometrico());
        values.put(COLUMN_PAIS_ORIGEN, passenger.getPaisOrigen());
        values.put(COLUMN_TIEMPO_RESPUESTA, passenger.getTiempoRespuesta());
        values.put(COLUMN_RESULTADO, passenger.getResultado());

        int rowsAffected = db.update(TABLE_PASSENGERS, values, COLUMN_ID + "=?",
                new String[]{String.valueOf(passenger.getId())});

        db.close();
        return rowsAffected;
    }

    /**
     * Delete a passenger from the database
     * @param id The passenger ID to delete
     * @return Number of rows affected
     */
    public int deletePassenger(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsAffected = db.delete(TABLE_PASSENGERS, COLUMN_ID + "=?",
                new String[]{String.valueOf(id)});
        db.close();
        return rowsAffected;
    }

    /**
     * Get passengers by result type
     * @param resultado The result type to filter by
     * @return List of passengers with the specified result
     */
    public List<Passenger> getPassengersByResult(String resultado) {
        List<Passenger> passengers = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PASSENGERS +
                           " WHERE " + COLUMN_RESULTADO + "=? ORDER BY " + COLUMN_FECHA_REGISTRO + " DESC";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{resultado});

        if (cursor.moveToFirst()) {
            do {
                Passenger passenger = new Passenger();
                passenger.setId(cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                passenger.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE)));
                passenger.setNumeroPasaporte(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NUMERO_PASAPORTE)));
                passenger.setTipoDatoBiometrico(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIPO_DATO_BIOMETRICO)));
                passenger.setPaisOrigen(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PAIS_ORIGEN)));
                passenger.setTiempoRespuesta(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TIEMPO_RESPUESTA)));
                passenger.setResultado(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESULTADO)));
                passenger.setFechaRegistro(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA_REGISTRO)));

                passengers.add(passenger);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return passengers;
    }

    /**
     * Get total count of passengers
     * @return Total number of passengers
     */
    public int getPassengerCount() {
        String countQuery = "SELECT COUNT(*) FROM " + TABLE_PASSENGERS;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(countQuery, null);

        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }

        cursor.close();
        db.close();
        return count;
    }

    /**
     * Check if a passenger with the given passport number already exists
     * @param numeroPasaporte The passport number to check
     * @return true if exists, false otherwise
     */
    public boolean isPassportExists(String numeroPasaporte) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT COUNT(*) FROM " + TABLE_PASSENGERS + " WHERE " + COLUMN_NUMERO_PASAPORTE + "=?";
        Cursor cursor = db.rawQuery(query, new String[]{numeroPasaporte});

        boolean exists = false;
        if (cursor.moveToFirst()) {
            exists = cursor.getInt(0) > 0;
        }

        cursor.close();
        db.close();
        return exists;
    }
}
