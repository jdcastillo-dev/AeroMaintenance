package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.Aeronave;
import cr.ac.ucenfotec.bl.entities.AeronaveComercial;
import cr.ac.ucenfotec.bl.entities.AeronaveCarga;
import cr.ac.ucenfotec.bl.entities.Motor;

import java.sql.*;
import java.util.ArrayList;

public class AeronaveDAOImpl implements AeronaveDAO {

    @Override
    public void registrar(Aeronave aeronave) throws SQLException {

        String sql = "INSERT INTO aeronaves " +
                "(matricula, fabricante, modelo, anio_fabricacion, " +
                "estado, tipo, capacidad_pasajeros, capacidad_carga) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            conexion.setAutoCommit(false);

            try (PreparedStatement statement = conexion.prepareStatement(sql)) {

                statement.setString(1, aeronave.getMatricula());
                statement.setString(2, aeronave.getFabricante());
                statement.setString(3, aeronave.getModelo());
                statement.setInt(4, aeronave.getAnioFabricacion());
                statement.setString(5, aeronave.getEstado());

                if (aeronave instanceof AeronaveComercial comercial) {

                    statement.setString(6, "Comercial");
                    statement.setInt(7, comercial.getCapacidadPasajeros());
                    statement.setNull(8, Types.DOUBLE);

                } else if (aeronave instanceof AeronaveCarga carga) {

                    statement.setString(6, "Carga");
                    statement.setNull(7, Types.INTEGER);
                    statement.setDouble(8, carga.getCapacidadCarga());

                } else {
                    throw new IllegalArgumentException(
                            "Tipo de aeronave no valido.");
                }

                statement.executeUpdate();

                registrarMotor(conexion, aeronave.getMotor1(),
                        aeronave.getMatricula(), 1);

                registrarMotor(conexion, aeronave.getMotor2(),
                        aeronave.getMatricula(), 2);

                conexion.commit();

            } catch (SQLException | RuntimeException e) {

                conexion.rollback();
                throw e;
            }
        }
    }

    private void registrarMotor(Connection conexion, Motor motor,
                                String matricula, int posicion)
            throws SQLException {

        String sql = "INSERT INTO motores " +
                "(numero_serie, fabricante, modelo, horas_vuelo, " +
                "estado, matricula, posicion) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, motor.getNumeroSerie());
            statement.setString(2, motor.getFabricante());
            statement.setString(3, motor.getModelo());
            statement.setDouble(4, motor.getHorasVuelo());
            statement.setString(5, motor.getEstado());
            statement.setString(6, matricula);
            statement.setInt(7, posicion);

            statement.executeUpdate();
        }
    }

    @Override
    public Aeronave buscar(String matricula) throws SQLException {

        String sql = "SELECT * FROM aeronaves WHERE matricula = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, matricula);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {
                    return reconstruirAeronave(conexion, resultado);
                }
            }
        }

        return null;
    }

    private Motor buscarMotor(Connection conexion,
                              String matricula, int posicion)
            throws SQLException {

        String sql = "SELECT * FROM motores " +
                "WHERE matricula = ? AND posicion = ?";

        try (PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, matricula);
            statement.setInt(2, posicion);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {

                    Motor motor = new Motor(
                            resultado.getString("numero_serie"),
                            resultado.getString("fabricante"),
                            resultado.getString("modelo"),
                            resultado.getDouble("horas_vuelo")
                    );

                    motor.setEstado(resultado.getString("estado"));

                    return motor;
                }
            }
        }

        throw new SQLException(
                "No se encontro el motor " + posicion +
                        " de la aeronave " + matricula);
    }

    private Aeronave reconstruirAeronave(Connection conexion,
                                         ResultSet resultado)
            throws SQLException {

        String matricula = resultado.getString("matricula");
        String fabricante = resultado.getString("fabricante");
        String modelo = resultado.getString("modelo");
        int anio = resultado.getInt("anio_fabricacion");
        String estado = resultado.getString("estado");
        String tipo = resultado.getString("tipo");

        Motor motor1 = buscarMotor(conexion, matricula, 1);
        Motor motor2 = buscarMotor(conexion, matricula, 2);

        Aeronave aeronave;

        if ("Comercial".equalsIgnoreCase(tipo)) {

            aeronave = new AeronaveComercial(
                    matricula, fabricante, modelo, anio,
                    motor1.getNumeroSerie(),
                    motor1.getFabricante(),
                    motor1.getModelo(),
                    motor1.getHorasVuelo(),
                    motor2.getNumeroSerie(),
                    motor2.getFabricante(),
                    motor2.getModelo(),
                    motor2.getHorasVuelo(),
                    resultado.getInt("capacidad_pasajeros")
            );

        } else if ("Carga".equalsIgnoreCase(tipo)) {

            aeronave = new AeronaveCarga(
                    matricula, fabricante, modelo, anio,
                    motor1.getNumeroSerie(),
                    motor1.getFabricante(),
                    motor1.getModelo(),
                    motor1.getHorasVuelo(),
                    motor2.getNumeroSerie(),
                    motor2.getFabricante(),
                    motor2.getModelo(),
                    motor2.getHorasVuelo(),
                    resultado.getDouble("capacidad_carga")
            );

        } else {

            throw new SQLException("Tipo de aeronave desconocido: " + tipo);
        }

        aeronave.setEstado(estado);
        aeronave.getMotor1().setEstado(motor1.getEstado());
        aeronave.getMotor2().setEstado(motor2.getEstado());

        return aeronave;
    }

    @Override
    public ArrayList<Aeronave> listar() throws SQLException {

        ArrayList<Aeronave> aeronaves = new ArrayList<>();

        String sql = "SELECT * FROM aeronaves ORDER BY matricula";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                Aeronave aeronave = reconstruirAeronave(
                        conexion, resultado);

                aeronaves.add(aeronave);
            }
        }

        return aeronaves;
    }

}