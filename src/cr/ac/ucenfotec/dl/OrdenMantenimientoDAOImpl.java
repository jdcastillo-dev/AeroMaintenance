package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.OrdenMantenimiento;
import cr.ac.ucenfotec.bl.entities.Aeronave;
import cr.ac.ucenfotec.bl.entities.Tecnico;

import java.sql.*;
import java.util.ArrayList;

public class OrdenMantenimientoDAOImpl
        implements OrdenMantenimientoDAO {

    private final AeronaveDAO aeronaveDAO;
    private final TecnicoDAO tecnicoDAO;

    public OrdenMantenimientoDAOImpl() {

        this.aeronaveDAO = new AeronaveDAOImpl();
        this.tecnicoDAO = new TecnicoDAOImpl();
    }

    @Override
    public void registrar(OrdenMantenimiento orden)
            throws SQLException {

        String sql = "INSERT INTO ordenes_mantenimiento " +
                "(id_orden, descripcion, fecha_creacion, " +
                "estado, matricula, id_tecnico) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, orden.getIdOrden());
            statement.setString(2, orden.getDescripcion());
            statement.setDate(3, Date.valueOf(orden.getFechaCreacion()));
            statement.setString(4, orden.getEstado());
            statement.setString(5, orden.getAeronave().getMatricula());
            statement.setInt(6, orden.getTecnico().getIdTecnico());

            statement.executeUpdate();
        }
    }

    @Override
    public OrdenMantenimiento buscar(int idOrden)
            throws SQLException {

        String sql = "SELECT * FROM ordenes_mantenimiento " +
                "WHERE id_orden = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, idOrden);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {

                    return reconstruirOrden(resultado);
                }
            }
        }

        return null;
    }

    private OrdenMantenimiento reconstruirOrden(ResultSet resultado)
            throws SQLException {

        String matricula = resultado.getString("matricula");
        int idTecnico = resultado.getInt("id_tecnico");

        Aeronave aeronave = aeronaveDAO.buscar(matricula);
        Tecnico tecnico = tecnicoDAO.buscar(idTecnico);

        if (aeronave == null) {
            throw new SQLException(
                    "No se encontro la aeronave asociada a la orden.");
        }

        if (tecnico == null) {
            throw new SQLException(
                    "No se encontro el tecnico asociado a la orden.");
        }

        return new OrdenMantenimiento(
                resultado.getInt("id_orden"),
                resultado.getString("descripcion"),
                resultado.getDate("fecha_creacion").toLocalDate(),
                resultado.getString("estado"),
                aeronave,
                tecnico
        );
    }

    @Override
    public ArrayList<OrdenMantenimiento> listar()
            throws SQLException {

        ArrayList<OrdenMantenimiento> ordenes = new ArrayList<>();

        String sql = "SELECT * FROM ordenes_mantenimiento " +
                "ORDER BY id_orden";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                OrdenMantenimiento orden = reconstruirOrden(resultado);

                ordenes.add(orden);
            }
        }

        return ordenes;
    }
}
