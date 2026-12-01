package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.Hangar;
import cr.ac.ucenfotec.bl.entities.Aeronave;
import cr.ac.ucenfotec.bl.exceptions.HangarLlenoException;
import java.sql.*;
import java.util.ArrayList;

public class HangarDAOImpl implements HangarDAO {

    private final AeronaveDAO aeronaveDAO;

    public HangarDAOImpl() {
        this.aeronaveDAO = new AeronaveDAOImpl();
    }

    @Override
    public void registrar(Hangar hangar)
            throws SQLException {

        String sql = "INSERT INTO hangares " +
                "(id_hangar, nombre, ubicacion, capacidad) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, hangar.getIdHangar());
            statement.setString(2, hangar.getNombre());
            statement.setString(3, hangar.getUbicacion());
            statement.setInt(4, hangar.getCapacidad());

            statement.executeUpdate();
        }
    }

    @Override
    public Hangar buscar(int idHangar)
            throws SQLException {

        String sql = "SELECT * FROM hangares " +
                "WHERE id_hangar = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, idHangar);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {
                    return reconstruirHangar(resultado);
                }
            }
        }

        return null;
    }

    // Reconstruir hangar desde la base de datos
    private Hangar reconstruirHangar(ResultSet resultado)
            throws SQLException {

        Hangar hangar = new Hangar(
                resultado.getInt("id_hangar"),
                resultado.getString("nombre"),
                resultado.getString("ubicacion"),
                resultado.getInt("capacidad")
        );

        String sql = "SELECT matricula FROM hangar_aeronave " +
                "WHERE id_hangar = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, hangar.getIdHangar());

            try (ResultSet aeronaves = statement.executeQuery()) {

                while (aeronaves.next()) {

                    Aeronave aeronave = aeronaveDAO.buscar(
                            aeronaves.getString("matricula"));

                    if (aeronave == null) {
                        throw new SQLException(
                                "No se encontro la aeronave asignada.");
                    }

                    try {

                        hangar.agregarAeronave(aeronave);

                    } catch (HangarLlenoException |
                             IllegalArgumentException e) {

                        throw new SQLException(
                                "Error al reconstruir el hangar.", e);
                    }
                }
            }
        }

        return hangar;
    }

    @Override
    public ArrayList<Hangar> listar()
            throws SQLException {

        ArrayList<Hangar> hangares = new ArrayList<>();

        String sql = "SELECT * FROM hangares " +
                "ORDER BY id_hangar";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {
                hangares.add(reconstruirHangar(resultado));
            }
        }

        return hangares;
    }

    @Override
    public void asignarAeronave(int idHangar, String matricula)
            throws SQLException {

        String sql = "INSERT INTO hangar_aeronave " +
                "(id_hangar, matricula) VALUES (?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, idHangar);
            statement.setString(2, matricula);

            statement.executeUpdate();
        }
    }

    @Override
    public boolean aeronaveAsignada(String matricula)
            throws SQLException {

        String sql = "SELECT matricula FROM hangar_aeronave " +
                "WHERE matricula = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, matricula);

            try (ResultSet resultado = statement.executeQuery()) {

                return resultado.next();
            }
        }
    }
}
