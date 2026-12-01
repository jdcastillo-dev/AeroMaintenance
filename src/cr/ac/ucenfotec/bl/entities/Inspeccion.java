package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;

public class Inspeccion {

    // Atributos
    private int idInspeccion;
    private String descripcion;
    private LocalDate fecha;
    private String resultado;
    private OrdenMantenimiento ordenMantenimiento;

    // Metodos
    // Constructor
    public Inspeccion(int idInspeccion, String descripcion,
                      OrdenMantenimiento ordenMantenimiento) {

        if (idInspeccion <= 0) {
            throw new IllegalArgumentException(
                    "El ID de la inspección debe ser mayor a cero.");
        }

        if (ordenMantenimiento == null) {
            throw new IllegalArgumentException(
                    "La orden de mantenimiento no puede ser nula.");
        }

        this.idInspeccion = idInspeccion;
        setDescripcion(descripcion);
        this.fecha = LocalDate.now();
        this.resultado = "Pendiente";
        this.ordenMantenimiento = ordenMantenimiento;
    }

    // Constructor para recuperar inspecciones de la base de datos
    public Inspeccion(int idInspeccion, String descripcion,
                      LocalDate fecha, String resultado,
                      OrdenMantenimiento ordenMantenimiento) {

        if (idInspeccion <= 0) {
            throw new IllegalArgumentException(
                    "El ID de la inspeccion debe ser mayor a cero.");
        }

        if (ordenMantenimiento == null) {
            throw new IllegalArgumentException(
                    "La orden de mantenimiento no puede ser nula.");
        }

        if (fecha == null) {
            throw new IllegalArgumentException(
                    "La fecha de la inspeccion no puede ser nula.");
        }

        this.idInspeccion = idInspeccion;
        setDescripcion(descripcion);
        this.fecha = fecha;
        setResultado(resultado);
        this.ordenMantenimiento = ordenMantenimiento;
    }

    // Getters
    public int getIdInspeccion() {
        return idInspeccion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getResultado() {
        return resultado;
    }

    public OrdenMantenimiento getOrdenMantenimiento() {
        return ordenMantenimiento;
    }

    // Setters
    public void setDescripcion(String descripcion) {

        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException(
                    "La descripción no puede estar vacía.");
        }

        this.descripcion = descripcion;
    }

    public void setResultado(String resultado) {

        if (resultado == null || resultado.isBlank()) {
            throw new IllegalArgumentException(
                    "El resultado no puede estar vacío.");
        }

        this.resultado = resultado;
    }

    // toString
    @Override
    public String toString() {
        return "ID Inspeccion: " + idInspeccion +
                "\nDescripcion: " + descripcion +
                "\nFecha: " + fecha +
                "\nResultado: " + resultado +
                "\nOrden: " + ordenMantenimiento.getIdOrden();
    }
}
