package br.edu.ifpr.agenda.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionSingleton{
    private static ConnectionSingleton instancia;

    private ConnectionSingleton() {}

    public static ConnectionSingleton getInstance() {
        if (instancia == null) {
            instancia = new ConnectionSingleton();
        }

        return instancia;
    }

    public Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/agenda";
            String user = "root";
            String password = "root";

            return DriverManager.getConnection(url, user, password);

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}

