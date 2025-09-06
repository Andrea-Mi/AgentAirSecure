package com.example.airsecureagent.utils;

import android.content.Context;
import android.widget.Toast;

import com.example.airsecureagent.database.PassengerDAO;
import com.example.airsecureagent.model.Passenger;

public class VerificationHelper {

    private Context context;
    private PassengerDAO passengerDAO;

    public VerificationHelper(Context context) {
        this.context = context;
        this.passengerDAO = new PassengerDAO(context);
    }

    /**
     * Verify passenger identity by passport number
     * @param passportNumber The passport number to verify
     * @return true if passenger exists and verification is successful
     */
    public boolean verifyPassengerIdentity(String passportNumber) {
        if (passportNumber == null || passportNumber.trim().isEmpty()) {
            Toast.makeText(context, "Número de pasaporte requerido", Toast.LENGTH_SHORT).show();
            return false;
        }

        // Check if passenger exists in database
        boolean exists = passengerDAO.isPassportExists(passportNumber.trim().toUpperCase());

        if (exists) {
            Toast.makeText(context, "✅ Pasajero verificado exitosamente", Toast.LENGTH_LONG).show();
            return true;
        } else {
            Toast.makeText(context, "❌ Pasajero no encontrado en el sistema", Toast.LENGTH_LONG).show();
            return false;
        }
    }

    /**
     * Get passenger details for verification
     * @param passportNumber The passport number
     * @return Passenger object or null if not found
     */
    public Passenger getPassengerForVerification(String passportNumber) {
        if (passportNumber == null || passportNumber.trim().isEmpty()) {
            return null;
        }

        // This would typically search by passport number
        // For now, we'll return null since we don't have a search by passport method
        // You might want to add this method to PassengerDAO
        return null;
    }

    /**
     * Simulate biometric verification
     * @param passenger The passenger to verify
     * @param biometricType The type of biometric verification
     * @return true if verification successful
     */
    public boolean simulateBiometricVerification(Passenger passenger, String biometricType) {
        if (passenger == null || biometricType == null) {
            return false;
        }

        // Simulate verification process
        try {
            Thread.sleep(1000); // Simulate processing time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 90% success rate for simulation
        boolean success = Math.random() < 0.9;

        String message = success ?
            "✅ Verificación biométrica exitosa (" + biometricType + ")" :
            "❌ Verificación biométrica fallida (" + biometricType + ")";

        Toast.makeText(context, message, Toast.LENGTH_LONG).show();
        return success;
    }
}
