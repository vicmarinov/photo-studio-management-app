/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author denis.demir
 */
public class PhotographerRepository {
    private final Connection connection;
    
    public PhotographerRepository(DBConnection connection) {
        this.connection = connection.getConnection();
    }
    
    private Photographer readPhotographer(ResultSet resultSet) throws SQLException {
        return new Photographer(
            resultSet.getInt("id"),
            resultSet.getString("name"),
            resultSet.getString("surname"),
            resultSet.getString("phone"),
            resultSet.getString("email"),
            resultSet.getString("town"),
            resultSet.getString("address")
        );
    }
    
    public List<Photographer> getAll() throws SQLException {
        return getAll(null);
    }
    
    public List<Photographer> getAll(String fullNameFilter) throws SQLException {
        List<Photographer> allPhotographers = new ArrayList<>();
        
        String filter = fullNameFilter == null || fullNameFilter.trim().isEmpty()
                ? "%"
                : "%" + fullNameFilter.trim().toLowerCase() + "%";
        
        try (
            PreparedStatement statement = connection.prepareStatement("""
                SELECT id, name, surname, phone, email, town, address
                FROM photographers
                WHERE LOWER(CONCAT_WS(' ', name, surname)) LIKE ?
                ORDER BY name, surname
            """);
        ) {
            statement.setString(1, filter);
            
            try (
                ResultSet resultSet = statement.executeQuery();
            ) {
                while (resultSet.next()) {
                    Photographer photographer = readPhotographer(resultSet);
                    allPhotographers.add(photographer);
                }
            }
        }
        
        return allPhotographers;
    }
    
    public Photographer getById(int id) throws SQLException {
        try (
            PreparedStatement statement = connection.prepareStatement("""
                SELECT id, name, surname, phone, email, town, address
                FROM photographers
                WHERE id = ?
            """);
        ) {
            statement.setInt(1, id);
            
            try (
                ResultSet resultSet = statement.executeQuery();
            ) {
                if (!resultSet.next()) {
                    return null;
                }
                
                Photographer photographer = readPhotographer(resultSet);
                return photographer;
            }
        }
    }
    
    public boolean insert(Photographer photographer) throws SQLException {
        try (
            PreparedStatement statement = connection.prepareStatement("""
                INSERT INTO photographers(name, surname, phone, email, town, address)
                VALUES (?, ?, ?, ?, ?, ?)
            """);
        ) {
            statement.setString(1, photographer.getName());
            statement.setString(2, photographer.getSurname());
            statement.setString(3, photographer.getPhone());
            statement.setString(4, photographer.getEmail());
            statement.setString(5, photographer.getTown());
            statement.setString(6, photographer.getAddress());
            
            int insertedRecords = statement.executeUpdate();
            return insertedRecords == 1;
        }
    }
    
    public boolean update(Photographer photographer) throws SQLException {
        try (
            PreparedStatement statement = connection.prepareStatement("""
                UPDATE photographers
                SET name = ?, surname = ?, phone = ?, email = ?, town = ?, address = ?
                WHERE id = ?
            """);
        ) {
            statement.setString(1, photographer.getName());
            statement.setString(2, photographer.getSurname());
            statement.setString(3, photographer.getPhone());
            statement.setString(4, photographer.getEmail());
            statement.setString(5, photographer.getTown());
            statement.setString(6, photographer.getAddress());
            
            statement.setInt(7, photographer.getId());
            
            int updatedRecords = statement.executeUpdate();
            return updatedRecords == 1;
        }
    }
    
    public boolean deleteById(int id) throws SQLException {
        try (
            PreparedStatement statement = connection.prepareStatement("""
                DELETE FROM photographers
                WHERE id = ?
            """);
        ) {
            statement.setInt(1, id);
            
            int deletedRecords = statement.executeUpdate();
            return deletedRecords == 1;
        }
    }
}