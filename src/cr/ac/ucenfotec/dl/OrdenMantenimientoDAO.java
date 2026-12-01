package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.OrdenMantenimiento;
import java.sql.SQLException;
import java.util.ArrayList;

public interface OrdenMantenimientoDAO {

    void registrar(OrdenMantenimiento orden) throws SQLException;

    OrdenMantenimiento buscar(int idOrden) throws SQLException;

    ArrayList<OrdenMantenimiento> listar() throws SQLException;

}
