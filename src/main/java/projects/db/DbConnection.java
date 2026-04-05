package projects.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import projects.exception.DbException;

public class DbConnection {

    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DATABASE = "projects";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    private static final String CONNECTION_URL =
        "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE 
        + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(CONNECTION_URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DbException("Unable to connect to database", e);
        }
    }
}