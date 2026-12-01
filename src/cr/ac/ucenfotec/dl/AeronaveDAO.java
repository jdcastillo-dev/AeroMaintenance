package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.Aeronave;
import java.sql.SQLException;
import java.util.ArrayList;

public interface AeronaveDAO {

    void registrar(Aeronave aeronave) throws SQLException;

    Aeronave buscar(String matricula) throws SQLException;

    ArrayList<Aeronave> listar() throws SQLException;

}
