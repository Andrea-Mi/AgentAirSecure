package com.example.airsecureagent.model;

public class Passenger {

    // Constants for biometric types
    public static final String TIPO_HUELLA = "Huella";
    public static final String TIPO_IRIS = "Iris";
    public static final String TIPO_PASAPORTE = "Pasaporte";

    // Constants for results
    public static final String RESULTADO_EXITO = "Éxito";
    public static final String RESULTADO_ERROR = "Error";
    public static final String RESULTADO_TIMEOUT = "Timeout";

    // Private fields
    private long id;
    private String nombre;
    private String numeroPasaporte;
    private String tipoDatoBiometrico;
    private String paisOrigen;
    private double tiempoRespuesta;
    private String resultado;
    private String fechaRegistro;

    // Default constructor
    public Passenger() {
    }

    // Constructor without ID (for new records)
    public Passenger(String nombre, String numeroPasaporte, String tipoDatoBiometrico,
                    String paisOrigen, double tiempoRespuesta, String resultado) {
        this.nombre = nombre;
        this.numeroPasaporte = numeroPasaporte;
        this.tipoDatoBiometrico = tipoDatoBiometrico;
        this.paisOrigen = paisOrigen;
        this.tiempoRespuesta = tiempoRespuesta;
        this.resultado = resultado;
    }

    // Constructor with all fields
    public Passenger(long id, String nombre, String numeroPasaporte, String tipoDatoBiometrico,
                    String paisOrigen, double tiempoRespuesta, String resultado, String fechaRegistro) {
        this.id = id;
        this.nombre = nombre;
        this.numeroPasaporte = numeroPasaporte;
        this.tipoDatoBiometrico = tipoDatoBiometrico;
        this.paisOrigen = paisOrigen;
        this.tiempoRespuesta = tiempoRespuesta;
        this.resultado = resultado;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumeroPasaporte() {
        return numeroPasaporte;
    }

    public void setNumeroPasaporte(String numeroPasaporte) {
        this.numeroPasaporte = numeroPasaporte;
    }

    public String getTipoDatoBiometrico() {
        return tipoDatoBiometrico;
    }

    public void setTipoDatoBiometrico(String tipoDatoBiometrico) {
        this.tipoDatoBiometrico = tipoDatoBiometrico;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public double getTiempoRespuesta() {
        return tiempoRespuesta;
    }

    public void setTiempoRespuesta(double tiempoRespuesta) {
        this.tiempoRespuesta = tiempoRespuesta;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", numeroPasaporte='" + numeroPasaporte + '\'' +
                ", tipoDatoBiometrico='" + tipoDatoBiometrico + '\'' +
                ", paisOrigen='" + paisOrigen + '\'' +
                ", tiempoRespuesta=" + tiempoRespuesta +
                ", resultado='" + resultado + '\'' +
                ", fechaRegistro='" + fechaRegistro + '\'' +
                '}';
    }
}
