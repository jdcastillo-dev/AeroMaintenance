package cr.ac.ucenfotec.bl.entities;

public abstract class Aeronave implements Reportable {

    // Atributos
    private String matricula;
    private String fabricante;
    private String modelo;
    private int anioFabricacion;
    private String estado;
    private Motor motor1;
    private Motor motor2;

    // Metodos
    // Constructor
    public Aeronave(String matricula, String fabricante,
                    String modelo, int anioFabricacion,
                    String serieMotor1, String fabricanteMotor1,
                    String modeloMotor1, double horasMotor1,
                    String serieMotor2, String fabricanteMotor2,
                    String modeloMotor2, double horasMotor2) {

        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException(
                    "La matrícula no puede estar vacía.");
        }

        if (fabricante == null || fabricante.isBlank()) {
            throw new IllegalArgumentException(
                    "El fabricante no puede estar vacío.");
        }

        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException(
                    "El modelo no puede estar vacío.");
        }

        if (anioFabricacion < 1903 ||
                anioFabricacion > java.time.Year.now().getValue()) {
            throw new IllegalArgumentException(
                    "El año de fabricación no es válido.");
        }

        if (serieMotor1 == null || serieMotor1.isBlank()) {
            throw new IllegalArgumentException(
                    "La serie del motor 1 no puede estar vacía.");
        }

        if (serieMotor2 == null || serieMotor2.isBlank()) {
            throw new IllegalArgumentException(
                    "La serie del motor 2 no puede estar vacía.");
        }

        this.matricula = matricula;
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.anioFabricacion = anioFabricacion;
        this.estado = "Operativa";

        this.motor1 = new Motor(serieMotor1,
                fabricanteMotor1, modeloMotor1, horasMotor1);

        this.motor2 = new Motor(serieMotor2,
                fabricanteMotor2, modeloMotor2, horasMotor2);
    }

    // Getters
    public String getMatricula() {
        return matricula;
    }

    public String getFabricante() {
        return fabricante;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public String getEstado() {
        return estado;
    }

    public Motor getMotor1() {
        return motor1;
    }

    public Motor getMotor2() {
        return motor2;
    }

    // Setters
    public void setEstado(String estado) {

        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException(
                    "El estado no puede estar vacío.");
        }

        if (!estado.equalsIgnoreCase("Operativa") &&
                !estado.equalsIgnoreCase("En mantenimiento") &&
                !estado.equalsIgnoreCase("Fuera de servicio")) {

            throw new IllegalArgumentException(
                    "El estado de la aeronave no es válido.");
        }

        this.estado = estado;
    }

    // toString
    @Override
    public String toString(){
        return "Matricula: " + matricula +
                "\nFabricante: " + fabricante +
                "\nModelo: " + modelo +
                "\nAño: " + anioFabricacion +
                "\nEstado: "  + estado;
    }

    // Implementacion de la interfaz Reportable
    @Override
    public String generarReporte() {
        return toString();
    }
}
