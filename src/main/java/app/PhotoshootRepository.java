/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author denis.demir
 */
public class PhotoshootRepository {
    private final Connection connection;
    private final PhotographerRepository photographerRepo;
    
    public PhotoshootRepository(DBConnection connection) {
        this.connection = connection.getConnection();
        photographerRepo = new PhotographerRepository(connection);
    }
    
    private Photoshoot readPhotoshoot(ResultSet resultSet) throws SQLException {
        int photographerId = resultSet.getInt("photographer_id");
        Photographer photographer = photographerRepo.getById(photographerId);
        
        Timestamp timestamp = resultSet.getTimestamp("date_time");
        LocalDateTime dateTime = timestamp.toLocalDateTime();
        
        return new Photoshoot(
            resultSet.getInt("id"),
            resultSet.getString("name"),
            resultSet.getString("type"),
            dateTime,
            resultSet.getString("location"),
            resultSet.getString("client_name"),
            resultSet.getString("client_phone"),
            resultSet.getString("client_email"),
            resultSet.getString("client_town"),
            resultSet.getString("client_address"),
            resultSet.getDouble("price"),
            resultSet.getBoolean("is_paid"),
            resultSet.getBoolean("is_completed"),
            photographer,
            resultSet.getString("notes")
        );
    }
    
    public List<Photoshoot> getAll() throws SQLException {
        return getAll(null);
    }
    
    public List<Photoshoot> getAll(String nameAndTypeFilter) throws SQLException {
        List<Photoshoot> allPhotoshoots = new ArrayList<>();
        
        String filter = nameAndTypeFilter == null || nameAndTypeFilter.trim().isBlank()
            ? "%"
            : "%" + nameAndTypeFilter.trim().toLowerCase() + "%";
        
        try (
            PreparedStatement statement = connection.prepareStatement("""
                SELECT
                    id, name, type, date_time, location, client_name,
                    client_phone, client_email, client_town, client_address,
                    price, is_paid, is_completed, photographer_id, notes
                FROM photoshoots
                WHERE LOWER(CONCAT_WS(' ', name, CONCAT_WS('', '(', type, ')'))) LIKE ?
                ORDER BY date_time, name
            """);
        ) {
            statement.setString(1, filter);
            
            try (
                ResultSet resultSet = statement.executeQuery();
            ) {
                while (resultSet.next()) {
                    Photoshoot photoshoot = readPhotoshoot(resultSet);
                    allPhotoshoots.add(photoshoot);
                }
            }
        }
        
        return allPhotoshoots;
    }
    
    public Photoshoot getById(int id) throws SQLException {
        try (
            PreparedStatement statement = connection.prepareStatement("""
                SELECT
                    id, name, type, date_time, location, client_name,
                    client_phone, client_email, client_town, client_address,
                    price, is_paid, is_completed, photographer_id, notes
                FROM photoshoots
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
                
                Photoshoot photoshoot = readPhotoshoot(resultSet);
                return photoshoot;
            }
        }
    }
    
    public List<Photoshoot> getByPhotographer(Photographer photographer) throws SQLException {
        List<Photoshoot> photoshoots = new ArrayList<>();
        
        try (
            PreparedStatement statement = connection.prepareStatement("""
                SELECT
                    id, name, type, date_time, location, client_name,
                    client_phone, client_email, client_town, client_address,
                    price, is_paid, is_completed, photographer_id, notes
                FROM photoshoots
                WHERE photographer_id = ?
                ORDER BY date_time, name
            """);
        ) {
            statement.setInt(1, photographer.getId());
            
            try (
                ResultSet resultSet = statement.executeQuery();
            ) {
                while (resultSet.next()) {
                    Photoshoot photoshoot = readPhotoshoot(resultSet);
                    photoshoots.add(photoshoot);
                }
            }
        }
        
        return photoshoots;
    }
    
    public boolean insert(Photoshoot photoshoot) throws SQLException {
        try (
            PreparedStatement statement = connection.prepareStatement("""
                INSERT INTO photoshoots(
                    name, type, date_time, location, client_name,
                    client_phone, client_email, client_town, client_address,
                    price, is_paid, is_completed, photographer_id, notes
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """);
        ) {
            statement.setString(1, photoshoot.getName());
            statement.setString(2, photoshoot.getType());
            statement.setTimestamp(3, Timestamp.valueOf(photoshoot.getDateTime()));
            statement.setString(4, photoshoot.getLocation());
            statement.setString(5, photoshoot.getClientName());
            statement.setString(6, photoshoot.getClientPhone());
            statement.setString(7, photoshoot.getClientEmail());
            statement.setString(8, photoshoot.getClientTown());
            statement.setString(9, photoshoot.getClientAddress());
            statement.setDouble(10, photoshoot.getPrice());
            statement.setBoolean(11, photoshoot.getIsPaid());
            statement.setBoolean(12, photoshoot.getIsCompleted());
            statement.setInt(13, photoshoot.getPhotographer().getId());
            statement.setString(14, photoshoot.getNotes());
            
            int insertedRecords = statement.executeUpdate();
            return insertedRecords == 1;
        }
    }
    
    public boolean update(Photoshoot photoshoot) throws SQLException {
        try (
            PreparedStatement statement = connection.prepareStatement("""
                UPDATE photoshoots                                                      
                SET
                    name = ?, type = ?, date_time = ?, location = ?,
                    client_name = ?, client_phone = ?, client_email = ?,
                    client_town = ?, client_address = ?, price = ?,
                    is_paid = ?, is_completed = ?, photographer_id = ?, notes = ?
                WHERE id = ?
            """);
        ) {
            statement.setString(1, photoshoot.getName());
            statement.setString(2, photoshoot.getType());
            statement.setTimestamp(3, Timestamp.valueOf(photoshoot.getDateTime()));
            statement.setString(4, photoshoot.getLocation());
            statement.setString(5, photoshoot.getClientName());
            statement.setString(6, photoshoot.getClientPhone());
            statement.setString(7, photoshoot.getClientEmail());
            statement.setString(8, photoshoot.getClientTown());
            statement.setString(9, photoshoot.getClientAddress());
            statement.setDouble(10, photoshoot.getPrice());
            statement.setBoolean(11, photoshoot.getIsPaid());
            statement.setBoolean(12, photoshoot.getIsCompleted());
            statement.setInt(13, photoshoot.getPhotographer().getId());
            statement.setString(14, photoshoot.getNotes());
            
            statement.setInt(15, photoshoot.getId());
            
            int updatedRecords = statement.executeUpdate();
            return updatedRecords == 1;
        }
    }
    
    public boolean deleteById(int id) throws SQLException {
        try (
            PreparedStatement statement = connection.prepareStatement("""
                DELETE FROM photoshoots
                WHERE id = ?
            """);
        ) {
            statement.setInt(1, id);
            
            int deletedRecords = statement.executeUpdate();
            return deletedRecords == 1;
        }
    }
}