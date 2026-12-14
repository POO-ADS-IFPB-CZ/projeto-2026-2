package database;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConFactory {

    public Connection getConnection()
            throws IOException, ClassNotFoundException,
            SQLException {
        Properties properties = new Properties();
        properties.load(
            new FileReader("database.properties"));
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(
                properties.getProperty("url"),
                properties.getProperty("user"),
                properties.getProperty("password"));
    }

}