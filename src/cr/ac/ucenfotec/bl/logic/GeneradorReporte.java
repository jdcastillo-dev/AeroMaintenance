package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.Aeronave;
import cr.ac.ucenfotec.bl.entities.OrdenMantenimiento;
import cr.ac.ucenfotec.bl.entities.Reportable;

public class GeneradorReporte {

    public String generarReporte(Reportable elemento) {

        if (elemento == null) {
            throw new IllegalArgumentException(
                    "No se puede generar el reporte.");
        }

        return elemento.generarReporte();
    }

    public String generarReporteAeronave(Aeronave aeronave) {

        return "\n=== REPORTE DE AERONAVE ===\n"
                + generarReporte(aeronave);
    }

    public String generarReporteOrden(OrdenMantenimiento orden) {

        return "\n=== REPORTE DE MANTENIMIENTO ===\n"
                + generarReporte(orden);
    }
}


