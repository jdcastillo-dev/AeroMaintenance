package cr.ac.ucenfotec.ui;

import java.util.Scanner;
import java.util.ArrayList;
import cr.ac.ucenfotec.bl.entities.Hangar;
import cr.ac.ucenfotec.bl.entities.Tecnico;
import cr.ac.ucenfotec.bl.entities.Aeronave;
import cr.ac.ucenfotec.bl.entities.Inspeccion;
import cr.ac.ucenfotec.bl.entities.OrdenMantenimiento;


public class VistaConsola {

    private final Scanner scanner;

    // Metodos
    // Constructor
    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    // Mostrar menu principal
    public void mostrarMenu() {

        System.out.println("\n=== AEROMAINTENANCE ===");
        System.out.println("1. Registrar aeronave");
        System.out.println("2. Consultar aeronave");
        System.out.println("3. Registrar tecnico");
        System.out.println("4. Mostrar tecnicos");
        System.out.println("5. Crear orden de mantenimiento");
        System.out.println("6. Mostrar ordenes de mantenimiento");
        System.out.println("7. Registrar inspeccion");
        System.out.println("8. Mostrar inspecciones");
        System.out.println("9. Registrar hangar");
        System.out.println("10. Mostrar hangares");
        System.out.println("11. Asignar aeronave a un hangar");
        System.out.println("12. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    // Leer texto
    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    // Leer numero entero
    public int leerEntero(String mensaje) {
        System.out.print(mensaje);

        while (!scanner.hasNextInt()) {
            System.out.println("Error: Ingrese un numero entero.");
            scanner.nextLine();
            System.out.print(mensaje);
        }

        int numero = scanner.nextInt();
        scanner.nextLine();

        return numero;
    }

    // Leer numero decimal
    public double leerDouble(String mensaje) {
        System.out.print(mensaje);

        while (!scanner.hasNextDouble()) {
            System.out.println("Error: Ingrese un numero valido.");
            scanner.nextLine();
            System.out.print(mensaje);
        }

        double numero = scanner.nextDouble();
        scanner.nextLine();

        return numero;
    }

    // Mostrar mensaje
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    // Mostrar error
    public void mostrarError(String mensaje) {
        System.out.println("Error: " + mensaje);
    }

    // Mostrar tecnicos registrados
    public void mostrarTecnicos(ArrayList<Tecnico> tecnicos) {

        mostrarMensaje("\n=== TECNICOS REGISTRADOS ===");

        if (tecnicos.isEmpty()) {
            mostrarMensaje("No hay tecnicos registrados.");
            return;
        }

        for (Tecnico tecnico : tecnicos) {
            mostrarMensaje("\n" + tecnico);
        }
    }

    // Mostrar ordenes de mantenimiento
    public void mostrarOrdenes(ArrayList<OrdenMantenimiento> ordenes) {

        mostrarMensaje("\n=== ORDENES DE MANTENIMIENTO ===");

        if (ordenes.isEmpty()) {
            mostrarMensaje("No hay ordenes registradas.");
            return;
        }

        for (OrdenMantenimiento orden : ordenes) {
            mostrarMensaje("\n" + orden);
        }
    }

    // Mostrar inspecciones registradas
    public void mostrarInspecciones(ArrayList<Inspeccion> inspecciones) {

        mostrarMensaje("\n=== INSPECCIONES REGISTRADAS ===");

        if (inspecciones.isEmpty()) {
            mostrarMensaje("No hay inspecciones registradas.");
            return;
        }

        for (Inspeccion inspeccion : inspecciones) {
            mostrarMensaje("\n" + inspeccion);
        }
    }

    // Mostrar hangares registrados
    public void mostrarHangares(ArrayList<Hangar> hangares) {

        mostrarMensaje("\n=== HANGARES REGISTRADOS ===");

        if (hangares.isEmpty()) {
            mostrarMensaje("No hay hangares registrados.");
            return;
        }

        for (Hangar hangar : hangares) {

            mostrarMensaje("\n" + hangar);
            mostrarMensaje("\nAeronaves asignadas:");

            var aeronaves = hangar.obtenerAeronaves();

            if (aeronaves.isEmpty()) {
                mostrarMensaje("No hay aeronaves asignadas.");
            } else {
                for (Aeronave aeronave : aeronaves) {
                    mostrarMensaje("\n" + aeronave);
                }
            }
        }
    }
}
