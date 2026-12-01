package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.*;
import cr.ac.ucenfotec.bl.exceptions.*;
import java.util.ArrayList;
import cr.ac.ucenfotec.dl.TecnicoDAO;
import cr.ac.ucenfotec.dl.TecnicoDAOImpl;
import java.sql.SQLException;
import cr.ac.ucenfotec.dl.AeronaveDAO;
import cr.ac.ucenfotec.dl.AeronaveDAOImpl;
import cr.ac.ucenfotec.dl.OrdenMantenimientoDAO;
import cr.ac.ucenfotec.dl.OrdenMantenimientoDAOImpl;
import cr.ac.ucenfotec.dl.InspeccionDAO;
import cr.ac.ucenfotec.dl.InspeccionDAOImpl;
import cr.ac.ucenfotec.dl.HangarDAO;
import cr.ac.ucenfotec.dl.HangarDAOImpl;

public class SistemaMantenimiento {

    // Atributos
    private String nombreEmpresa;
    private final TecnicoDAO tecnicoDAO;
    private final AeronaveDAO aeronaveDAO;
    private final OrdenMantenimientoDAO ordenDAO;
    private final InspeccionDAO inspeccionDAO;
    private final HangarDAO hangarDAO;

    // Metodos
    // Constructor
    public SistemaMantenimiento(String nombreEmpresa) {

        if (nombreEmpresa == null || nombreEmpresa.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre de la empresa no puede estar vacío.");
        }

        this.nombreEmpresa = nombreEmpresa;
        this.tecnicoDAO = new TecnicoDAOImpl();
        this.aeronaveDAO = new AeronaveDAOImpl();
        this.ordenDAO = new OrdenMantenimientoDAOImpl();
        this.inspeccionDAO = new InspeccionDAOImpl();
        this.hangarDAO = new HangarDAOImpl();
    }

    // Getters
    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    // Registrar aeronave
    public void registrarAeronave(Aeronave aeronave)
            throws RegistroDuplicadoException {

        if (aeronave == null) {
            throw new IllegalArgumentException(
                    "La aeronave no puede ser nula.");
        }

        try {

            if (aeronaveDAO.buscar(aeronave.getMatricula()) != null) {

                throw new RegistroDuplicadoException(
                        "Ya existe una aeronave con esa matricula.");
            }

            aeronaveDAO.registrar(aeronave);

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al registrar la aeronave en la base de datos.", e);
        }
    }

    // Registrar tecnico
    public void registrarTecnico(Tecnico tecnico)
            throws RegistroDuplicadoException {

        if (tecnico == null) {
            throw new IllegalArgumentException(
                    "El tecnico no puede ser nulo.");
        }

        try {

            if (tecnicoDAO.buscar(tecnico.getIdTecnico()) != null) {
                throw new RegistroDuplicadoException(
                        "Ya existe un tecnico con ese ID.");
            }

            tecnicoDAO.registrar(tecnico);

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Error al registrar el tecnico en la base de datos.", e);
        }
    }

    // Registrar orden de mantenimiento
    public void registrarOrden(OrdenMantenimiento orden)
            throws RegistroDuplicadoException,
            AeronaveNoEncontradaException,
            TecnicoNoEncontradoException {

        if (orden == null) {
            throw new IllegalArgumentException(
                    "Orden no valida.");
        }

        if (orden.getIdOrden() <= 0) {
            throw new IllegalArgumentException(
                    "El ID debe ser mayor a cero.");
        }

        // Validar aeronave registrada
        if (orden.getAeronave() == null ||
                buscarAeronave(
                        orden.getAeronave().getMatricula()) == null) {

            throw new AeronaveNoEncontradaException(
                    "La aeronave no esta registrada.");
        }

        // Validar tecnico registrado
        if (orden.getTecnico() == null ||
                buscarTecnico(
                        orden.getTecnico().getIdTecnico()) == null) {

            throw new TecnicoNoEncontradoException(
                    "El tecnico no esta registrado.");
        }

        try {

            // Verificar orden duplicada
            if (ordenDAO.buscar(orden.getIdOrden()) != null) {

                throw new RegistroDuplicadoException(
                        "Ya existe una orden con ese ID.");
            }

            ordenDAO.registrar(orden);

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al registrar la orden en la base de datos.", e);
        }
    }

    // Obtener aeronaves registradas
    public ArrayList<Aeronave> obtenerAeronaves() {

        try {

            return aeronaveDAO.listar();

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al consultar las aeronaves en la base de datos.", e);
        }
    }

    // Obtener tecnicos registrados
    public ArrayList<Tecnico> obtenerTecnicos() {

        try {

            return tecnicoDAO.listar();

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al consultar los tecnicos en la base de datos.", e);
        }
    }

    // Obtener inspecciones registradas
    public ArrayList<Inspeccion> obtenerInspecciones() {

        try {

            return inspeccionDAO.listar();

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al consultar las inspecciones en la base de datos.", e);
        }
    }

    // Buscar aeronave por matricula
    public Aeronave buscarAeronave(String matricula) {

        if (matricula == null || matricula.isBlank()) {
            return null;
        }

        try {

            return aeronaveDAO.buscar(matricula);

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al buscar la aeronave en la base de datos.", e);
        }
    }

    // Obtener aeronave registrada
    public Aeronave obtenerAeronave(String matricula)
            throws AeronaveNoEncontradaException {

        Aeronave aeronave = buscarAeronave(matricula);

        if (aeronave == null) {
            throw new AeronaveNoEncontradaException(
                    "No se encontro una aeronave con la matricula: "
                            + matricula);
        }

        return aeronave;
    }

    // Buscar tecnico por ID
    public Tecnico buscarTecnico(int idTecnico) {

        try {

            return tecnicoDAO.buscar(idTecnico);

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al buscar el tecnico en la base de datos.", e);
        }
    }

    // Obtener tecnico registrado
    public Tecnico obtenerTecnico(int idTecnico)
            throws TecnicoNoEncontradoException {

        Tecnico tecnico = buscarTecnico(idTecnico);

        if (tecnico == null) {
            throw new TecnicoNoEncontradoException(
                    "No se encontro un tecnico con el ID: "
                            + idTecnico);
        }

        return tecnico;
    }

    // Buscar orden por ID
    public OrdenMantenimiento buscarOrden(int idOrden) {

        try {

            return ordenDAO.buscar(idOrden);

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al buscar la orden en la base de datos.", e);
        }
    }

    // Obtener orden de mantenimiento registrada
    public ArrayList<OrdenMantenimiento> obtenerOrdenes() {

        try {
            return ordenDAO.listar();

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Error al consultar las ordenes en la base de datos.", e);
        }
    }

    // Obtener orden de mantenimiento registrada
    public OrdenMantenimiento obtenerOrden(int idOrden)
            throws OrdenNoEncontradaException {

        OrdenMantenimiento orden = buscarOrden(idOrden);

        if (orden == null) {
            throw new OrdenNoEncontradaException(
                    "No se encontro una orden con el ID: " + idOrden);
        }

        return orden;
    }

    // Registrar inspeccion
    public void registrarInspeccion(Inspeccion inspeccion)
            throws OrdenNoEncontradaException,
            RegistroDuplicadoException {

        if (inspeccion == null) {
            throw new IllegalArgumentException(
                    "Inspeccion no valida.");
        }

        // Validar ID
        if (inspeccion.getIdInspeccion() <= 0) {
            throw new IllegalArgumentException(
                    "El ID debe ser mayor a cero.");
        }

        // Validar orden registrada
        OrdenMantenimiento orden =
                inspeccion.getOrdenMantenimiento();

        if (orden == null ||
                buscarOrden(orden.getIdOrden()) == null) {

            throw new OrdenNoEncontradaException(
                    "La orden de mantenimiento no esta registrada.");
        }

        try {

            // Verificar inspeccion duplicada
            if (inspeccionDAO.buscar(
                    inspeccion.getIdInspeccion()) != null) {

                throw new RegistroDuplicadoException(
                        "El ID de inspeccion ya existe.");
            }

            inspeccionDAO.registrar(inspeccion);

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al registrar la inspeccion en la base de datos.", e);
        }
    }

    // Registrar hangar
    public void registrarHangar(Hangar hangar)
            throws RegistroDuplicadoException {

        if (hangar == null) {
            throw new IllegalArgumentException(
                    "Hangar no valido.");
        }

        // Validar ID
        if (hangar.getIdHangar() <= 0) {
            throw new IllegalArgumentException(
                    "El ID del hangar debe ser mayor a cero.");
        }

        try {

            // Verificar hangar duplicado
            if (hangarDAO.buscar(hangar.getIdHangar()) != null) {

                throw new RegistroDuplicadoException(
                        "El ID del hangar ya existe.");
            }

            hangarDAO.registrar(hangar);

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al registrar el hangar en la base de datos.", e);
        }
    }

    // Buscar hangar por ID
    public Hangar buscarHangar(int idHangar) {

        try {

            return hangarDAO.buscar(idHangar);

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al buscar el hangar en la base de datos.", e);
        }
    }

    // Obtener hangar registrado
    public Hangar obtenerHangar(int idHangar)
            throws HangarNoEncontradoException {

        Hangar hangar = buscarHangar(idHangar);

        if (hangar == null) {
            throw new HangarNoEncontradoException(
                    "No se encontro un hangar con el ID: " + idHangar);
        }

        return hangar;
    }

    // Asignar aeronave a un hangar existente
    public void asignarAeronaveHangar(int idHangar, String matricula)
            throws HangarNoEncontradoException,
            AeronaveNoEncontradaException,
            HangarLlenoException {

        Hangar hangar = obtenerHangar(idHangar);
        Aeronave aeronave = obtenerAeronave(matricula);

        // Verificar si la aeronave ya esta asignada
        if (aeronaveEnOtroHangar(aeronave)) {
            throw new IllegalArgumentException(
                    "La aeronave ya esta asignada a un hangar.");
        }

        // Validar capacidad del hangar
        hangar.agregarAeronave(aeronave);

        try {

            // Guardar asignacion en la base de datos
            hangarDAO.asignarAeronave(
                    idHangar, aeronave.getMatricula());

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al asignar la aeronave al hangar.", e);
        }
    }

    // Obtener hangares registrados
    public ArrayList<Hangar> obtenerHangares() {

        try {

            return hangarDAO.listar();

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al consultar los hangares en la base de datos.", e);
        }
    }

    // Generar reporte de aeronave
    public String generarReporteAeronave(
            String matricula, GeneradorReporte generador)
            throws AeronaveNoEncontradaException {

        if (generador == null) {
            throw new IllegalArgumentException(
                    "Generador de reportes no disponible.");
        }

        Aeronave aeronave = obtenerAeronave(matricula);

        return generador.generarReporteAeronave(aeronave);
    }

    // Verificar si una aeronave esta asignada a un hangar
    public boolean aeronaveEnOtroHangar(Aeronave aeronave) {

        if (aeronave == null) {
            throw new IllegalArgumentException(
                    "La aeronave no puede ser nula.");
        }

        try {

            return hangarDAO.aeronaveAsignada(
                    aeronave.getMatricula());

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Error al verificar la asignacion de la aeronave.", e);
        }
    }
}