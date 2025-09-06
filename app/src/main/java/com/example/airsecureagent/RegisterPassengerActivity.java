package com.example.airsecureagent;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.airsecureagent.database.PassengerDAO;
import com.example.airsecureagent.model.Passenger;

public class RegisterPassengerActivity extends AppCompatActivity {

    private CardView btnHuella, btnIris, btnPasaporte;
    private EditText editNombrePasajero;
    private EditText editNumeroPasaporte;
    private Spinner spinnerCountry;
    private EditText editTiempoRespuesta;
    private RadioGroup radioGroupResultado;
    private LinearLayout btnRegistrar;
    private CardView btnBack;

    private PassengerDAO passengerDAO;
    private String selectedBiometricType = "";
    private RadioButton radioExito, radioError, radioTimeout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_passenger);

        initializeViews();
        setupCountrySpinner();
        setClickListeners();

        passengerDAO = new PassengerDAO(this);
    }

    private void initializeViews() {
        btnHuella = findViewById(R.id.btnHuella);
        btnIris = findViewById(R.id.btnIris);
        btnPasaporte = findViewById(R.id.btnPasaporte);
        editNombrePasajero = findViewById(R.id.editNombrePasajero);
        editNumeroPasaporte = findViewById(R.id.editNumeroPasaporte);
        spinnerCountry = findViewById(R.id.spinnerCountry);
        editTiempoRespuesta = findViewById(R.id.editTiempoRespuesta);
        radioGroupResultado = findViewById(R.id.radioGroupResultado);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnBack = findViewById(R.id.btnBack);

        radioExito = findViewById(R.id.radioExito);
        radioError = findViewById(R.id.radioError);
        radioTimeout = findViewById(R.id.radioTimeout);
    }

    private void setupCountrySpinner() {
        String[] countries = getResources().getStringArray(R.array.countries);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
            android.R.layout.simple_spinner_item, countries) {
            @Override
            public View getDropDownView(int position, View convertView, android.view.ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                view.setBackgroundColor(getResources().getColor(R.color.card_dark, null));
                return view;
            }
        };
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCountry.setAdapter(adapter);
    }

    private void setClickListeners() {
        // Biometric type buttons
        btnHuella.setOnClickListener(v -> selectBiometricType(Passenger.TIPO_HUELLA, btnHuella));
        btnIris.setOnClickListener(v -> selectBiometricType(Passenger.TIPO_IRIS, btnIris));
        btnPasaporte.setOnClickListener(v -> selectBiometricType(Passenger.TIPO_PASAPORTE, btnPasaporte));

        // Register button
        btnRegistrar.setOnClickListener(v -> registerPassenger());

        // Back button
        btnBack.setOnClickListener(v -> {
            finish(); // Return to previous activity
        });
    }

    private void selectBiometricType(String type, CardView selectedButton) {
        // Reset all buttons
        resetBiometricButtons();

        // Set selected button with accent color
        selectedButton.setCardBackgroundColor(getResources().getColor(R.color.button_selected, null));
        selectedBiometricType = type;
    }

    private void resetBiometricButtons() {
        int defaultColor = getResources().getColor(R.color.button_secondary, null);
        btnHuella.setCardBackgroundColor(defaultColor);
        btnIris.setCardBackgroundColor(defaultColor);
        btnPasaporte.setCardBackgroundColor(defaultColor);
    }

    private void registerPassenger() {
        // Validate inputs
        if (!validateInputs()) {
            return;
        }

        // Get form data
        String nombrePasajero = editNombrePasajero.getText().toString().trim();
        String numeroPasaporte = editNumeroPasaporte.getText().toString().trim().toUpperCase();
        String country = spinnerCountry.getSelectedItem().toString();
        String timeText = editTiempoRespuesta.getText().toString().trim();
        double responseTime = Double.parseDouble(timeText);
        String result = getSelectedResult();

        // Simulate connection result based on business rules
        result = simulateConnectionResult(country, responseTime, result);

        // Create passenger object with new fields
        Passenger passenger = new Passenger(nombrePasajero, numeroPasaporte, selectedBiometricType, country, responseTime, result);

        // Save to database
        long id = passengerDAO.insertPassenger(passenger);

        if (id > 0) {
            Toast.makeText(this, "✅ " + getString(R.string.registro_exitoso) + "\nPasajero: " + nombrePasajero, Toast.LENGTH_LONG).show();
            clearForm();
        } else {
            Toast.makeText(this, getString(R.string.error_registro), Toast.LENGTH_SHORT).show();
        }
    }

    private boolean validateInputs() {
        // Validate passenger name
        String nombrePasajero = editNombrePasajero.getText().toString().trim();
        if (nombrePasajero.isEmpty()) {
            editNombrePasajero.setError("El nombre es obligatorio");
            return false;
        }
        if (nombrePasajero.length() < 2) {
            editNombrePasajero.setError("El nombre debe tener al menos 2 caracteres");
            return false;
        }

        // Validate passport number
        String numeroPasaporte = editNumeroPasaporte.getText().toString().trim();
        if (numeroPasaporte.isEmpty()) {
            editNumeroPasaporte.setError("El número de pasaporte es obligatorio");
            return false;
        }
        if (numeroPasaporte.length() < 6) {
            editNumeroPasaporte.setError("El número de pasaporte debe tener al menos 6 caracteres");
            return false;
        }

        // Validate biometric type
        if (selectedBiometricType.isEmpty()) {
            Toast.makeText(this, "Selecciona un tipo de dato biométrico", Toast.LENGTH_SHORT).show();
            return false;
        }

        // Validate response time
        String timeText = editTiempoRespuesta.getText().toString().trim();
        if (timeText.isEmpty()) {
            editTiempoRespuesta.setError(getString(R.string.error_campo_vacio));
            return false;
        }

        try {
            double time = Double.parseDouble(timeText);
            if (time <= 0) {
                editTiempoRespuesta.setError(getString(R.string.error_tiempo_invalido));
                return false;
            }
        } catch (NumberFormatException e) {
            editTiempoRespuesta.setError("Tiempo inválido");
            return false;
        }

        // Validate result selection
        if (radioGroupResultado.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Selecciona un resultado", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private String getSelectedResult() {
        int selectedId = radioGroupResultado.getCheckedRadioButtonId();
        if (selectedId == R.id.radioExito) {
            return Passenger.RESULTADO_EXITO;
        } else if (selectedId == R.id.radioError) {
            return Passenger.RESULTADO_ERROR;
        } else if (selectedId == R.id.radioTimeout) {
            return Passenger.RESULTADO_TIMEOUT;
        }
        return "";
    }

    private String simulateConnectionResult(String country, double responseTime, String userResult) {
        // Business rules for simulation

        // If response time > 8 seconds, simulate timeout
        if (responseTime > 8.0) {
            return Passenger.RESULTADO_TIMEOUT;
        }

        // If country is Guatemala or México, simulate error (for testing)
        if (country.equals("Guatemala") || country.equals("México")) {
            // 70% chance of error
            if (Math.random() < 0.7) {
                return Passenger.RESULTADO_ERROR;
            }
        }

        // Otherwise use the user selected result
        return userResult;
    }

    private void clearForm() {
        resetBiometricButtons();
        selectedBiometricType = "";
        editNombrePasajero.setText("");
        editNumeroPasaporte.setText("");
        spinnerCountry.setSelection(0);
        editTiempoRespuesta.setText("");
        radioGroupResultado.clearCheck();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
