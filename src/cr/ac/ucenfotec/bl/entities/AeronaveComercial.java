package cr.ac.ucenfotec.bl.entities;

public class AeronaveComercial extends Aeronave {

    // Atributos
    private int capacidadPasajeros;

    // Metodos
    // Constructor
    public AeronaveComercial(String matricula, String fabricante,
                             String modelo, int anioFabricacion,
                             String serieMotor1, String fabricanteMotor1,
                             String modeloMotor1, double horasMotor1,
                             String serieMotor2, String fabricanteMotor2,
                             String modeloMotor2, double horasMotor2,
                             int capacidadPasajeros) {

        super(matricula, fabricante, modelo, anioFabricacion,
                serieMotor1, fabricanteMotor1, modeloMotor1, horasMotor1,
                serieMotor2, fabricanteMotor2, modeloMotor2, horasMotor2);

        setCapacidadPasajeros(capacidadPasajeros);
    }

    // Getter
    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    // Setter
    public void setCapacidadPasajeros(int capacidadPasajeros) {

        if (capacidadPasajeros <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad de pasajeros debe ser mayor a cero.");
        }

        this.capacidadPasajeros = capacidadPasajeros;
    }

    // toString
    @Override
    public String toString() {
        return super.toString() +
                "\nTipo: Comercial" +
                "\nCapacidad de pasajeros: " + capacidadPasajeros;
    }
}
