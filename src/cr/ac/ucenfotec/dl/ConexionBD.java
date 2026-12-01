package cr.ac.ucenfotec.dl;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {

    public static Connection obtenerConexion() throws SQLException {

        Properties propiedades = new Properties();

        try (FileInputStream archivo = new FileInputStream("db.properties")) {

            propiedades.load(archivo);

        } catch (IOException e) {
            throw new SQLException(
                    "Error al leer el archivo db.properties.", e);
        }

        String url = propiedades.getProperty("db.url");
        String usuario = propiedades.getProperty("db.user");
        String contrasena = propiedades.getProperty("db.password");

        return DriverManager.getConnection(url, usuario, contrasena);
    }
}
