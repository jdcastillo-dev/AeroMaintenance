package cr.ac.ucenfotec.bl.entities;

public class Tecnico {

    // Atributos
    private int idTecnico;
    private String nombre;
    private String especialidad;
    private String numeroLicencia;
    private boolean activo;

    // Metodos
    // Constructor
    public Tecnico(int idTecnico, String nombre,
                   String especialidad, String numeroLicencia) {

        if (idTecnico <= 0) {
            throw new IllegalArgumentException(
                    "El ID del técnico debe ser mayor a cero.");
        }

        this.idTecnico = idTecnico;
        setNombre(nombre);
        setEspecialidad(especialidad);
        setNumeroLicencia(numeroLicencia);
        this.activo = true;
    }

    // Getters
    public int getIdTecnico() {
        return idTecnico;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getNumeroLicencia() {
        return numeroLicencia;
    }

    public boolean isActivo() {
        return activo;
    }

    // Setters
    public void setNombre(String nombre) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre del técnico no puede estar vacío.");
        }

        this.nombre = nombre;
    }

    public void setEspecialidad(String especialidad) {

        if (especialidad == null || especialidad.isBlank()) {
            throw new IllegalArgumentException(
                    "La especialidad no puede estar vacía.");
        }

        this.especialidad = especialidad;
    }

    public void setNumeroLicencia(String numeroLicencia) {

        if (numeroLicencia == null || numeroLicencia.isBlank()) {
            throw new IllegalArgumentException(
                    "El número de licencia no puede estar vacío.");
        }

        this.numeroLicencia = numeroLicencia;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    // toString
    @Override
    public String toString() {
        return "ID Tecnico: " + idTecnico +
                "\nNombre: " + nombre +
                "\nEspecialidad: " + especialidad +
                "\nNumero de licencia: " + numeroLicencia +
                "\nActivo: " + (activo ? "Si" : "No");
    }
}
