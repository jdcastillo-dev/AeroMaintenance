package cr.ac.ucenfotec.bl.entities;

import java.util.ArrayList;
import cr.ac.ucenfotec.bl.exceptions.HangarLlenoException;

public class Hangar {

    // Atributos
    private int idHangar;
    private String nombre;
    private String ubicacion;
    private int capacidad;
    private ArrayList<Aeronave> aeronaves;

    // Metodos
    // Constructor
    public Hangar(int idHangar, String nombre,
                  String ubicacion, int capacidad) {

        if (idHangar <= 0) {
            throw new IllegalArgumentException(
                    "El ID del hangar debe ser mayor a cero.");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre del hangar no puede estar vacío.");
        }

        if (ubicacion == null || ubicacion.isBlank()) {
            throw new IllegalArgumentException(
                    "La ubicación no puede estar vacía.");
        }

        if (capacidad <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad debe ser mayor a cero.");
        }

        this.idHangar = idHangar;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.capacidad = capacidad;
        this.aeronaves = new ArrayList<>();
    }

    // Getters
    public int getIdHangar() {
        return idHangar;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public int getCapacidad() {
        return capacidad;
    }

    // Agregar aeronave al hangar
    public void agregarAeronave(Aeronave aeronave)
            throws HangarLlenoException {

        if (aeronave == null) {
            throw new IllegalArgumentException(
                    "La aeronave no es valida.");
        }

        if (contieneAeronave(aeronave)) {
            throw new IllegalArgumentException(
                    "La aeronave ya se encuentra en el hangar.");
        }

        if (aeronaves.size() >= capacidad) {
            throw new HangarLlenoException(
                    "El hangar ha alcanzado su capacidad maxima.");
        }

        aeronaves.add(aeronave);
    }

    // Obtener aeronaves asignadas al hangar
    public ArrayList<Aeronave> obtenerAeronaves() {
        return new ArrayList<>(aeronaves);
    }

    // toString
    @Override
    public String toString() {
        return "ID Hangar: " + idHangar +
                "\nNombre: " + nombre +
                "\nUbicacion: " + ubicacion +
                "\nCapacidad: " + capacidad +
                "\nAeronaves registradas: " + aeronaves.size();
    }

    // Verificar si una aeronave pertenece al hangar
    public boolean contieneAeronave(Aeronave aeronave) {

        if (aeronave == null) {
            return false;
        }

        for (Aeronave registrada : aeronaves) {
            if (registrada.getMatricula().equalsIgnoreCase(
                    aeronave.getMatricula())) {
                return true;
            }
        }

        return false;
    }
    }
