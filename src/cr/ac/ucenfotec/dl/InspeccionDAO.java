package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.Inspeccion;
import java.sql.SQLException;
import java.util.ArrayList;

public interface InspeccionDAO {

    void registrar(Inspeccion inspeccion)
            throws SQLException;

    Inspeccion buscar(int idInspeccion)
            throws SQLException;

    ArrayList<Inspeccion> listar()
            throws SQLException;
}
