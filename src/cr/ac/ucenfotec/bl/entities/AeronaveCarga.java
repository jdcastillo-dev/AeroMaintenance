package cr.ac.ucenfotec.bl.entities;

public class AeronaveCarga extends Aeronave {

    // Atributos
    private double capacidadCarga;

    // Metodos
    // Constructor
    public AeronaveCarga(String matricula, String fabricante,
                         String modelo, int anioFabricacion,
                         String serieMotor1, String fabricanteMotor1,
                         String modeloMotor1, double horasMotor1,
                         String serieMotor2, String fabricanteMotor2,
                         String modeloMotor2, double horasMotor2,
                         double capacidadCarga) {

        super(matricula, fabricante, modelo, anioFabricacion,
                serieMotor1, fabricanteMotor1, modeloMotor1, horasMotor1,
                serieMotor2, fabricanteMotor2, modeloMotor2, horasMotor2);

        setCapacidadCarga(capacidadCarga);
    }

    // Getter
    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    // Setter
    public void setCapacidadCarga(double capacidadCarga) {

        if (!Double.isFinite(capacidadCarga) || capacidadCarga <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad de carga debe ser mayor a cero y finita.");
        }

        this.capacidadCarga = capacidadCarga;
    }

    // toString
    @Override
    public String toString() {
        return super.toString() +
                "\nTipo: Carga" +
                "\nCapacidad de carga: " + capacidadCarga + " kg";
    }
}