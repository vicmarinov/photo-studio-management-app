/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author victor.marinov
 */
public class DBConnection implements AutoCloseable {
    private static final String DEFAULT_URL = "jdbc:sqlite:database.sqlite";
    private final Connection connection;
    
    public DBConnection() throws SQLException {
        this(DEFAULT_URL);
    }
    
    public DBConnection(String databaseURL) throws SQLException {
        connection = DriverManager.getConnection(databaseURL);
    }
    
    public Connection getConnection() {
        return connection;
    }
    
    @Override
    public void close() {
        try {
            if (connection == null || connection.isClosed()) {
                return;
            }
            
            connection.close();
            
        } catch (SQLException error) {
            System.err.println("Error while closing connection: " + error.getMessage());
        }
    }
}