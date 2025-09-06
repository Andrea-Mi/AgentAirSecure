package com.example.airsecureagent.utils;

import android.content.Context;
import android.widget.Toast;

import com.example.airsecureagent.database.PassengerDAO;
import com.example.airsecureagent.model.Passenger;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataGenerator {

    private Context context;
    private PassengerDAO passengerDAO;
    private Random random;

    // Sample data arrays
    private String[] sampleNames = {
        "Juan Carlos Pérez", "María Elena González", "Roberto Antonio Silva",
        "Ana Sofía Martínez", "Carlos Eduardo López", "Isabella Rodriguez",
        "Fernando José Ramírez", "Valentina Castro", "Diego Alejandro Morales",
        "Camila Andrea Herrera", "Sebastian Vargas", "Natalia Jiménez"
    };

    private String[] sampleCountries = {
        "Estados Unidos", "México", "Guatemala", "Colombia", "España",
        "Argentina", "Chile", "Perú", "Brasil", "Francia"
    };

    private String[] biometricTypes = {
        Passenger.TIPO_HUELLA, Passenger.TIPO_IRIS, Passenger.TIPO_PASAPORTE
    };

    private String[] results = {
        Passenger.RESULTADO_EXITO, Passenger.RESULTADO_ERROR, Passenger.RESULTADO_TIMEOUT
    };

    public DataGenerator(Context context) {
        this.context = context;
        this.passengerDAO = new PassengerDAO(context);
        this.random = new Random();
    }

    /**
     * Generate sample data for testing
     * @param count Number of sample passengers to generate
     */
    public void generateSampleData(int count) {
        List<Passenger> samplePassengers = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            Passenger passenger = generateRandomPassenger(i + 1);
            samplePassengers.add(passenger);
        }

        // Insert all sample passengers
        int successCount = 0;
        for (Passenger passenger : samplePassengers) {
            long id = passengerDAO.insertPassenger(passenger);
            if (id > 0) {
                successCount++;
            }
        }

        Toast.makeText(context,
            "✅ Datos de muestra generados: " + successCount + "/" + count + " pasajeros",
            Toast.LENGTH_LONG).show();
    }

    /**
     * Generate a random passenger for testing
     * @param index Index for unique passport generation
     * @return Random passenger object
     */
    private Passenger generateRandomPassenger(int index) {
        String name = sampleNames[random.nextInt(sampleNames.length)];
        String passport = generateRandomPassport(index);
        String country = sampleCountries[random.nextInt(sampleCountries.length)];
        String biometricType = biometricTypes[random.nextInt(biometricTypes.length)];

        // Generate realistic response time (0.5 to 8.5 seconds)
        double responseTime = 0.5 + (random.nextDouble() * 8.0);
        responseTime = Math.round(responseTime * 100.0) / 100.0; // Round to 2 decimals

        // Generate result based on some logic
        String result = generateRealisticResult(country, responseTime);

        return new Passenger(name, passport, biometricType, country, responseTime, result);
    }

    /**
     * Generate a random passport number
     * @param index Index for uniqueness
     * @return Random passport number
     */
    private String generateRandomPassport(int index) {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder passport = new StringBuilder();

        // Add 2 random letters
        for (int i = 0; i < 2; i++) {
            passport.append(letters.charAt(random.nextInt(letters.length())));
        }

        // Add 6 digits with index to ensure uniqueness
        passport.append(String.format("%06d", 100000 + index));

        return passport.toString();
    }

    /**
     * Generate realistic result based on country and response time
     * @param country The country
     * @param responseTime The response time
     * @return Realistic result
     */
    private String generateRealisticResult(String country, double responseTime) {
        // If response time is too high, likely timeout
        if (responseTime > 7.0) {
            return random.nextDouble() < 0.7 ? Passenger.RESULTADO_TIMEOUT : Passenger.RESULTADO_ERROR;
        }

        // Some countries might have higher error rates (for testing)
        if (country.equals("Guatemala") || country.equals("México")) {
            double rand = random.nextDouble();
            if (rand < 0.6) return Passenger.RESULTADO_EXITO;
            else if (rand < 0.85) return Passenger.RESULTADO_ERROR;
            else return Passenger.RESULTADO_TIMEOUT;
        }

        // Default distribution: 80% success, 15% error, 5% timeout
        double rand = random.nextDouble();
        if (rand < 0.8) return Passenger.RESULTADO_EXITO;
        else if (rand < 0.95) return Passenger.RESULTADO_ERROR;
        else return Passenger.RESULTADO_TIMEOUT;
    }

    /**
     * Check if database is empty
     * @return true if database has no passengers
     */
    public boolean isDatabaseEmpty() {
        return passengerDAO.getPassengerCount() == 0;
    }

    /**
     * Clear all data from database (for testing)
     */
    public void clearAllData() {
        // This would require adding a method to PassengerDAO
        // For now, just show a message
        Toast.makeText(context, "Función de limpiar datos no implementada", Toast.LENGTH_SHORT).show();
    }
}
