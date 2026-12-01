package cr.ac.ucenfotec.ui;

import cr.ac.ucenfotec.bl.entities.*;
import cr.ac.ucenfotec.bl.exceptions.*;
import cr.ac.ucenfotec.bl.logic.GeneradorReporte;
import cr.ac.ucenfotec.bl.logic.SistemaMantenimiento;

public class Controlador {

    // Atributos
    private final VistaConsola vista;
    private final SistemaMantenimiento sistema;
    private final GeneradorReporte generadorReporte;

    // Metodos
    // Constructor
    public Controlador() {
        this.vista = new VistaConsola();
        this.sistema = new SistemaMantenimiento(
                "AeroMaintenance Costa Rica"
        );
        this.generadorReporte = new GeneradorReporte();
    }

    // Iniciar el sistema
    public void iniciar() {

        int opcion;

        do {
            vista.mostrarMenu();
            opcion = vista.leerEntero("");

            try {

                switch (opcion) {

                    case 1:
                        registrarAeronave();
                        break;

                    case 2:
                        consultarAeronave();
                        break;

                    case 3:
                        registrarTecnico();
                        break;

                    case 4:
                        mostrarTecnicos();
                        break;

                    case 5:
                        crearOrdenMantenimiento();
                        break;

                    case 6:
                        mostrarOrdenes();
                        break;

                    case 7:
                        registrarInspeccion();
                        break;

                    case 8:
                        mostrarInspecciones();
                        break;

                    case 9:
                        registrarHangar();
                        break;

                    case 10:
                        mostrarHangares();
                        break;

                    case 11:
                        asignarAeronaveHangar();
                        break;

                    case 12:
                        vista.mostrarMensaje(
                                "Gracias por utilizar AeroMaintenance."
                        );
                        break;

                    default:
                        vista.mostrarError("Opcion invalida.");
                }

            } catch (IllegalStateException e) {

                vista.mostrarError(e.getMessage());

            }

        } while (opcion != 12);
    }

    // Registrar aeronave
    private void registrarAeronave() {

        vista.mostrarMensaje("\n=== REGISTRAR AERONAVE ===");

        vista.mostrarMensaje("1. Aeronave comercial");
        vista.mostrarMensaje("2. Aeronave de carga");

        int tipo = vista.leerEntero("Seleccione el tipo: ");

        if (tipo != 1 && tipo != 2) {
            vista.mostrarError("Tipo de aeronave invalido.");
            return;
        }

        String matricula = vista.leerTexto("Matricula: ");
        String fabricante = vista.leerTexto("Fabricante: ");
        String modelo = vista.leerTexto("Modelo: ");
        int anio = vista.leerEntero("Año de fabricacion: ");

        int pasajeros = 0;
        double carga = 0;

        if (tipo == 1) {
            pasajeros = vista.leerEntero("Capacidad de pasajeros: ");
        } else {
            carga = vista.leerDouble("Capacidad de carga (kg): ");
        }

        vista.mostrarMensaje("\n=== DATOS DEL MOTOR 1 ===");

        String serieMotor1 = vista.leerTexto("Numero de serie: ");
        String fabricanteMotor1 = vista.leerTexto("Fabricante: ");
        String modeloMotor1 = vista.leerTexto("Modelo: ");
        double horasMotor1 = vista.leerDouble("Horas de vuelo: ");

        vista.mostrarMensaje("\n=== DATOS DEL MOTOR 2 ===");

        String serieMotor2 = vista.leerTexto("Numero de serie: ");
        String fabricanteMotor2 = vista.leerTexto("Fabricante: ");
        String modeloMotor2 = vista.leerTexto("Modelo: ");
        double horasMotor2 = vista.leerDouble("Horas de vuelo: ");

        try {
            Aeronave aeronave;

            if (tipo == 1) {

                aeronave = new AeronaveComercial(
                        matricula, fabricante, modelo, anio,
                        serieMotor1, fabricanteMotor1, modeloMotor1, horasMotor1,
                        serieMotor2, fabricanteMotor2, modeloMotor2, horasMotor2,
                        pasajeros
                );

            } else {

                aeronave = new AeronaveCarga(
                        matricula, fabricante, modelo, anio,
                        serieMotor1, fabricanteMotor1, modeloMotor1, horasMotor1,
                        serieMotor2, fabricanteMotor2, modeloMotor2, horasMotor2,
                        carga
                );
            }

            sistema.registrarAeronave(aeronave);
            vista.mostrarMensaje("Aeronave registrada correctamente.");

        } catch (IllegalArgumentException |
                 RegistroDuplicadoException e) {

            vista.mostrarError(e.getMessage());
        }
    }

    // Consultar aeronave
    private void consultarAeronave() {

        vista.mostrarMensaje("\n=== CONSULTAR AERONAVE ===");

        String matricula = vista.leerTexto(
                "Ingrese la matricula de la aeronave: "
        );

        try {
            String reporte = sistema.generarReporteAeronave(
                    matricula, generadorReporte
            );

            vista.mostrarMensaje(reporte);

        } catch (IllegalArgumentException |
                 AeronaveNoEncontradaException e) {

            vista.mostrarError(e.getMessage());
        }
    }

    // Registrar tecnico
    private void registrarTecnico() {

        vista.mostrarMensaje("\n=== REGISTRAR TECNICO ===");

        int idTecnico = vista.leerEntero("ID del tecnico: ");
        String nombre = vista.leerTexto("Nombre: ");
        String especialidad = vista.leerTexto("Especialidad: ");
        String licencia = vista.leerTexto("Numero de licencia: ");

        try {
            Tecnico tecnico = new Tecnico(
                    idTecnico, nombre, especialidad, licencia
            );

            sistema.registrarTecnico(tecnico);
            vista.mostrarMensaje("Tecnico registrado correctamente.");

        } catch (IllegalArgumentException |
                 RegistroDuplicadoException e) {

            vista.mostrarError(e.getMessage());
        }
    }

    // Mostrar tecnicos registrados
    private void mostrarTecnicos() {
        vista.mostrarTecnicos(sistema.obtenerTecnicos());
    }

    // Crear orden de mantenimiento
    private void crearOrdenMantenimiento() {

        vista.mostrarMensaje("\n=== CREAR ORDEN DE MANTENIMIENTO ===");

        int idOrden = vista.leerEntero("ID de la orden: ");
        String descripcion = vista.leerTexto("Descripcion: ");
        String matricula = vista.leerTexto("Matricula de la aeronave: ");

        try {
            Aeronave aeronave = sistema.obtenerAeronave(matricula);

            int idTecnico = vista.leerEntero("ID del tecnico: ");

            Tecnico tecnico = sistema.obtenerTecnico(idTecnico);

            OrdenMantenimiento orden = new OrdenMantenimiento(
                    idOrden, descripcion, aeronave, tecnico
            );

            sistema.registrarOrden(orden);
            vista.mostrarMensaje("Orden registrada correctamente.");

        } catch (IllegalArgumentException |
                 RegistroDuplicadoException |
                 AeronaveNoEncontradaException |
                 TecnicoNoEncontradoException e) {

            vista.mostrarError(e.getMessage());
        }
    }

    // Mostrar ordenes de mantenimiento
    private void mostrarOrdenes() {
        vista.mostrarOrdenes(sistema.obtenerOrdenes());
    }

    // Registrar inspeccion
    private void registrarInspeccion() {

        vista.mostrarMensaje("\n=== REGISTRAR INSPECCION ===");

        int idInspeccion = vista.leerEntero("ID de la inspeccion: ");
        String descripcion = vista.leerTexto("Descripcion: ");
        int idOrden = vista.leerEntero("ID de la orden de mantenimiento: ");

        try {
            OrdenMantenimiento orden = sistema.obtenerOrden(idOrden);

            Inspeccion inspeccion = new Inspeccion(
                    idInspeccion, descripcion, orden
            );

            String resultado = vista.leerTexto("Resultado: ");

            inspeccion.setResultado(resultado);

            sistema.registrarInspeccion(inspeccion);
            vista.mostrarMensaje("Inspeccion registrada correctamente.");

        } catch (IllegalArgumentException |
                 OrdenNoEncontradaException |
                 RegistroDuplicadoException e) {

            vista.mostrarError(e.getMessage());
        }
    }

    // Mostrar inspecciones registradas
    private void mostrarInspecciones() {
        vista.mostrarInspecciones(sistema.obtenerInspecciones());
    }

    // Registrar hangar
    private void registrarHangar() {

        vista.mostrarMensaje("\n=== REGISTRAR HANGAR ===");

        int idHangar = vista.leerEntero("ID del hangar: ");
        String nombre = vista.leerTexto("Nombre del hangar: ");
        String ubicacion = vista.leerTexto("Ubicacion: ");
        int capacidad = vista.leerEntero("Capacidad de aeronaves: ");

        try {
            Hangar hangar = new Hangar(
                    idHangar, nombre, ubicacion, capacidad
            );

            sistema.registrarHangar(hangar);
            vista.mostrarMensaje("Hangar registrado correctamente.");

        } catch (IllegalArgumentException |
                 RegistroDuplicadoException e) {

            vista.mostrarError(e.getMessage());
        }
    }

    // Mostrar hangares registrados
    private void mostrarHangares() {
        vista.mostrarHangares(sistema.obtenerHangares());
    }

    // Asignar aeronave a un hangar
    private void asignarAeronaveHangar() {

        vista.mostrarMensaje("\n=== ASIGNAR AERONAVE A HANGAR ===");

        int idHangar = vista.leerEntero("ID del hangar: ");
        String matricula = vista.leerTexto("Matricula de la aeronave: ");

        try {
            sistema.asignarAeronaveHangar(idHangar, matricula);

            vista.mostrarMensaje(
                    "Aeronave asignada correctamente al hangar."
            );

        } catch (HangarNoEncontradoException |
                 AeronaveNoEncontradaException |
                 HangarLlenoException |
                 IllegalArgumentException e) {

            vista.mostrarError(e.getMessage());
        }
    }
}
