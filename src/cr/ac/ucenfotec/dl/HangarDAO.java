package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.Hangar;
import java.sql.SQLException;
import java.util.ArrayList;

public interface HangarDAO {

    void registrar(Hangar hangar)
            throws SQLException;

    Hangar buscar(int idHangar)
            throws SQLException;

    ArrayList<Hangar> listar()
            throws SQLException;

    void asignarAeronave(int idHangar, String matricula)
            throws SQLException;

    boolean aeronaveAsignada(String matricula)
            throws SQLException;
}
