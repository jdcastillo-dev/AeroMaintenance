package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.Tecnico;
import java.sql.*;
import java.util.ArrayList;

public class TecnicoDAOImpl implements TecnicoDAO {

    @Override
    public void registrar(Tecnico tecnico) throws SQLException {

        String sql = "INSERT INTO tecnicos " +
                "(id_tecnico, nombre, especialidad, numero_licencia, activo) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, tecnico.getIdTecnico());
            statement.setString(2, tecnico.getNombre());
            statement.setString(3, tecnico.getEspecialidad());
            statement.setString(4, tecnico.getNumeroLicencia());
            statement.setBoolean(5, tecnico.isActivo());

            statement.executeUpdate();
        }
    }

    @Override
    public Tecnico buscar(int idTecnico) throws SQLException {

        String sql = "SELECT * FROM tecnicos WHERE id_tecnico = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, idTecnico);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {

                    Tecnico tecnico = new Tecnico(
                            resultado.getInt("id_tecnico"),
                            resultado.getString("nombre"),
                            resultado.getString("especialidad"),
                            resultado.getString("numero_licencia")
                    );

                    tecnico.setActivo(resultado.getBoolean("activo"));

                    return tecnico;
                }
            }
        }

        return null;
    }

    @Override
    public ArrayList<Tecnico> listar() throws SQLException {

        ArrayList<Tecnico> tecnicos = new ArrayList<>();

        String sql = "SELECT * FROM tecnicos ORDER BY id_tecnico";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                Tecnico tecnico = new Tecnico(
                        resultado.getInt("id_tecnico"),
                        resultado.getString("nombre"),
                        resultado.getString("especialidad"),
                        resultado.getString("numero_licencia")
                );

                tecnico.setActivo(resultado.getBoolean("activo"));

                tecnicos.add(tecnico);
            }
        }

        return tecnicos;
    }
}
