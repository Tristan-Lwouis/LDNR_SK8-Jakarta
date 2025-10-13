package db;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Un singleton de connexion à la DB.
 *
 * @author Herbert Caffarel
 */
public final class DBConnector {

    private static Connection conn = null;

    private DBConnector() {
    }

    public static Connection getConnection() throws RuntimeException {
        if (conn != null) {
            return conn;
        }
        try (var is = DBConnector.class.getClassLoader().getResourceAsStream("dbconfig.properties")) {
            // Récupération de la configuration du serveur dans le fichier
            // dbconfig.properties qui se trouve dans le répertoire resources
            var properties = new Properties();
            properties.load(is);
            // Charger le driver de la DB
            // inutile théoriquement mais dans la pratique en Jakarta si
            Class.forName("org.mariadb.jdbc.Driver");
            String url = "jdbc:mariadb://"
                + properties.getProperty("serverurl")
                + ":" + properties.getProperty("port")
                + "/" + properties.getProperty("dbname");
            conn = DriverManager.getConnection(
                url,
                properties.getProperty("login"),
                properties.getProperty("password")
            );
        } catch (ClassNotFoundException | SQLException | IOException ex) {
            throw new RuntimeException("Connexion à la DB impossible", ex);
        }
        return conn;
    }

    public static void closeConnection() throws RuntimeException {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                throw new RuntimeException("Fermeture de la connexion à la DB impossible", ex);
            }
        }
    }
}
