package com.example.airsecureagent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.airsecureagent.utils.VerificationHelper;
import com.example.airsecureagent.utils.DataGenerator;
import com.example.airsecureagent.database.PassengerDAO;

public class MainActivity extends AppCompatActivity {

    private CardView cardRegistrarPasajero;
    private CardView cardVerificarIdentidad;
    private CardView cardHistorial;
    private CardView cardAlertas;
    private CardView btnNotifications;
    private CardView btnExit;

    private VerificationHelper verificationHelper;
    private DataGenerator dataGenerator;
    private PassengerDAO passengerDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setClickListeners();

        verificationHelper = new VerificationHelper(this);
        dataGenerator = new DataGenerator(this);
        passengerDAO = new PassengerDAO(this);

        // Check if app is empty and offer to generate sample data
        checkAndOfferSampleData();
    }

    private void initializeViews() {
        cardRegistrarPasajero = findViewById(R.id.cardRegistrarPasajero);
        cardVerificarIdentidad = findViewById(R.id.cardVerificarIdentidad);
        cardHistorial = findViewById(R.id.cardHistorial);
        cardAlertas = findViewById(R.id.cardAlertas);
        btnNotifications = findViewById(R.id.btnNotifications);
        btnExit = findViewById(R.id.btnExit);
    }

    private void setClickListeners() {
        cardRegistrarPasajero.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterPassengerActivity.class);
            startActivity(intent);
        });

        cardVerificarIdentidad.setOnClickListener(v -> {
            // For now, just show a verification message
            Toast.makeText(this, "🔍 Función de verificación de identidad", Toast.LENGTH_SHORT).show();
        });

        cardHistorial.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PassengerHistoryActivity.class);
            startActivity(intent);
        });

        cardAlertas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AlertsAndReportsActivity.class);
            startActivity(intent);
        });

        btnNotifications.setOnClickListener(v -> {
            Toast.makeText(this, "🔔 Sin notificaciones nuevas", Toast.LENGTH_SHORT).show();
        });

        btnExit.setOnClickListener(v -> {
            finish();
        });
    }

    private void checkAndOfferSampleData() {
        if (dataGenerator.isDatabaseEmpty()) {
            Toast.makeText(this, "Base de datos vacía. Generando datos de muestra...", Toast.LENGTH_LONG).show();
            dataGenerator.generateSampleData(10);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh any data if needed when returning to main activity
    }
}
