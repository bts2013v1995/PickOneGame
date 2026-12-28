package database;
import java.io.File;

import java.sql.*;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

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
                new FileInputStream("db.properties")) {

            properties.load(input);

        } catch (IOException e) {

            throw new SQLException(
                "Could not load database configuration.", e
            );
        }

        String url = properties.getProperty("url");
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");

        return DriverManager.getConnection(
            url, user, password
        );
    }
}