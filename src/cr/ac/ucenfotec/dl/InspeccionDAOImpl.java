package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.Inspeccion;
import cr.ac.ucenfotec.bl.entities.OrdenMantenimiento;
import java.sql.*;
import java.util.ArrayList;

public class InspeccionDAOImpl implements InspeccionDAO {

    private final OrdenMantenimientoDAO ordenDAO;

    public InspeccionDAOImpl() {
        this.ordenDAO = new OrdenMantenimientoDAOImpl();
    }

    @Override
    public void registrar(Inspeccion inspeccion)
            throws SQLException {

        String sql = "INSERT INTO inspecciones " +
                "(id_inspeccion, descripcion, fecha, " +
                "resultado, id_orden) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, inspeccion.getIdInspeccion());
            statement.setString(2, inspeccion.getDescripcion());
            statement.setDate(3, Date.valueOf(inspeccion.getFecha()));
            statement.setString(4, inspeccion.getResultado());
            statement.setInt(5, inspeccion.getOrdenMantenimiento().getIdOrden());

            statement.executeUpdate();
        }
    }

    @Override
    public Inspeccion buscar(int idInspeccion)
            throws SQLException {

        String sql = "SELECT * FROM inspecciones " +
                "WHERE id_inspeccion = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, idInspeccion);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {
                    return reconstruirInspeccion(resultado);
                }
            }
        }

        return null;
    }

    // Reconstruir inspeccion desde la base de datos
    private Inspeccion reconstruirInspeccion(ResultSet resultado)
            throws SQLException {

        int idOrden = resultado.getInt("id_orden");

        OrdenMantenimiento orden = ordenDAO.buscar(idOrden);

        if (orden == null) {
            throw new SQLException(
                    "No se encontro la orden asociada a la inspeccion.");
        }

        return new Inspeccion(
                resultado.getInt("id_inspeccion"),
                resultado.getString("descripcion"),
                resultado.getDate("fecha").toLocalDate(),
                resultado.getString("resultado"),
                orden
        );
    }

    @Override
    public ArrayList<Inspeccion> listar()
            throws SQLException {

        ArrayList<Inspeccion> inspecciones = new ArrayList<>();

        String sql = "SELECT * FROM inspecciones " +
                "ORDER BY id_inspeccion";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {
                inspecciones.add(reconstruirInspeccion(resultado));
            }
        }

        return inspecciones;
    }
}