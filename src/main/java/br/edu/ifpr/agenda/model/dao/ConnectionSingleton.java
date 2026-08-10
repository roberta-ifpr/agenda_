package br.edu.ifpr.agenda.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionSingleton {

    private static volatile ConnectionSingleton instancia;

    private ConnectionSingleton() {}

    public static ConnectionSingleton getInstance() {
        if (instancia == null) {
            synchronized (ConnectionSingleton.class) {
                if (instancia == null) {
                    instancia = new ConnectionSingleton();
                }
            }
        }
        return instancia;
    }

    public Connection getConnection() {
        String url = "jdbc:mysql://localhost:3306/agenda";
        String user = "root";
        String password = "root";
        try {
            return DriverManager.getConnection(url, user, password);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}