
package database;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection()
            throws SQLException {

        Properties properties = new Properties();

        File file = new File("db.properties");

        System.out.println("Working Directory: "
                + System.getProperty("user.dir"));

        System.out.println("Config File Path: "
                + file.getAbsolutePath());

        System.out.println("File Exists: "
                + file.exists());

        try (FileInputStream input =
                new FileInputStream(file)) {

            properties.load(input);

        } catch (IOException e) {

            throw new SQLException(
                "Could not load database configuration.", e
            );
        }

        String url = properties.getProperty("url");
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");

        if (url == null || user == null || password == null) {
            throw new SQLException(
                "Database properties are missing. Check db.properties."
            );
        }

        return DriverManager.getConnection(
            url, user, password
        );
    }
}
