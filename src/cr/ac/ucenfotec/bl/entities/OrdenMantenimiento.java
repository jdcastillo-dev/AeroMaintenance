package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;

public class OrdenMantenimiento implements Reportable {

    // Atributos
    private int idOrden;
    private String descripcion;
    private LocalDate fechaCreacion;
    private String estado;
    private Aeronave aeronave;
    private Tecnico tecnico;

    // Metodos
    // Constructor
    public OrdenMantenimiento(int idOrden, String descripcion,
                              Aeronave aeronave, Tecnico tecnico) {

        if (idOrden <= 0) {
            throw new IllegalArgumentException(
                    "El ID de la orden debe ser mayor a cero.");
        }

        if (aeronave == null) {
            throw new IllegalArgumentException(
                    "La aeronave no puede ser nula.");
        }

        this.idOrden = idOrden;
        setDescripcion(descripcion);
        this.fechaCreacion = LocalDate.now();
        this.estado = "Pendiente";
        this.aeronave = aeronave;
        setTecnico(tecnico);
    }

    // Constructor para recuperar ordenes desde la base de datos
    public OrdenMantenimiento(int idOrden, String descripcion,
                              LocalDate fechaCreacion, String estado,
                              Aeronave aeronave, Tecnico tecnico) {

        if (idOrden <= 0) {
            throw new IllegalArgumentException(
                    "El ID de la orden debe ser mayor a cero.");
        }

        if (aeronave == null) {
            throw new IllegalArgumentException(
                    "La aeronave no puede ser nula.");
        }

        if (fechaCreacion == null) {
            throw new IllegalArgumentException(
                    "La fecha de creacion no puede ser nula.");
        }

        if (tecnico == null) {
            throw new IllegalArgumentException(
                    "El tecnico no puede ser nulo.");
        }

        this.idOrden = idOrden;
        setDescripcion(descripcion);
        this.fechaCreacion = fechaCreacion;
        setEstado(estado);
        this.aeronave = aeronave;
        this.tecnico = tecnico;
    }

    // Getters
    public int getIdOrden() {
        return idOrden;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public Aeronave getAeronave() {
        return aeronave;
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    // Setters
    public void setDescripcion(String descripcion) {

        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException(
                    "La descripción no puede estar vacía.");
        }

        this.descripcion = descripcion;
    }

    public void setEstado(String estado) {

        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException(
                    "El estado no puede estar vacío.");
        }

        if (!estado.equalsIgnoreCase("Pendiente") &&
                !estado.equalsIgnoreCase("En proceso") &&
                !estado.equalsIgnoreCase("Completada") &&
                !estado.equalsIgnoreCase("Cancelada")) {

            throw new IllegalArgumentException(
                    "El estado de la orden no es válido.");
        }

        this.estado = estado;
    }

    public void setTecnico(Tecnico tecnico) {

        if (tecnico == null) {
            throw new IllegalArgumentException(
                    "El técnico no puede ser nulo.");
        }

        if (!tecnico.isActivo()) {
            throw new IllegalArgumentException(
                    "El técnico debe estar activo.");
        }

        this.tecnico = tecnico;
    }

    // toString
    @Override
    public String toString() {
        return "ID Orden: " + idOrden +
                "\nDescripcion: " + descripcion +
                "\nFecha: " + fechaCreacion +
                "\nEstado: " + estado +
                "\nAeronave: " + aeronave.getModelo() +
                "\nTecnico: " + tecnico.getNombre();
    }

    // Implementacion de la interfaz Reportable
    @Override
    public String generarReporte() {
        return toString();
    }
}
