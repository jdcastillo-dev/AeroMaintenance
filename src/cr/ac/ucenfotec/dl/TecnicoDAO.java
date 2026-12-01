package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.Tecnico;
import java.sql.SQLException;
import java.util.ArrayList;

public interface TecnicoDAO {

    void registrar(Tecnico tecnico) throws SQLException;

    Tecnico buscar(int idTecnico) throws SQLException;

    ArrayList<Tecnico> listar() throws SQLException;
}
