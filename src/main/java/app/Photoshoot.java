/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author stanimir.lozanov
 */
public class Photoshoot {
    private int id;
    private String name;
    private String type;
    private LocalDateTime dateTime;
    private String location;
    private String clientName;
    private String clientPhone;
    private String clientEmail;
    private String clientTown;
    private String clientAddress;
    private double price;
    private boolean isPaid;
    private boolean isCompleted;
    private Photographer photographer;
    private String notes;
    
    public Photoshoot(
        String name, String type, LocalDateTime dateTime, String location,
        String clientName, String clientPhone, String clientEmail,
        String clientTown, String clientAddress,
        double price, boolean isPaid, boolean isCompleted,
        Photographer photographer, String notes
    ) {
        this.name = name;
        this.type = type;
        this.dateTime = dateTime;
        this.location = location;
        this.clientName = clientName;
        this.clientPhone = clientPhone;
        this.clientEmail = clientEmail;
        this.clientTown = clientTown;
        this.clientAddress = clientAddress;
        this.price = price;
        this.isPaid = isPaid;
        this.isCompleted = isCompleted;
        this.photographer = photographer;
        this.notes = notes;
    }

    public Photoshoot(
        int id,
        String name, String type, LocalDateTime dateTime, String location,
        String clientName, String clientPhone, String clientEmail,
        String clientTown, String clientAddress,
        double price, boolean isPaid, boolean isCompleted,
        Photographer photographer, String notes
    ) {
        this(
            name, type, dateTime, location,
            clientName, clientPhone, clientEmail, clientTown, clientAddress,
            price, isPaid, isCompleted,
            photographer, notes
        );
        this.id = id;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getLocation() { return location; }
    public String getClientName() { return clientName; }
    public String getClientPhone() { return clientPhone; }
    public String getClientEmail() { return clientEmail; }
    public String getClientTown() { return clientTown; }
    public String getClientAddress() { return clientAddress; }
    public double getPrice() { return price; }
    public boolean getIsPaid() { return isPaid; }
    public boolean getIsCompleted() { return isCompleted; }
    public Photographer getPhotographer() { return photographer; }
    public String getNotes() { return notes; }
    
    @Override
    public String toString () {
        return name + " " + "(" + type + ")";
    }
    
    public static List<String> validate(
        String name, String type, LocalDateTime dateTime, String location,
        String clientName, String clientPhone, String clientEmail,
        String clientTown, String clientAddress,
        double price, boolean isPaid, boolean isCompleted,
        Photographer photographer, String notes
    ) {
        List<String> errorMessages = new ArrayList<>();
        
        name           = name.trim();
        type           = type.trim();
        location       = location.trim();
        clientName     = clientName.trim();
        clientPhone    = clientPhone.trim();
        clientEmail    = clientEmail.trim();
        clientTown     = clientTown.trim();
        clientAddress  = clientAddress.trim();
        notes          = notes.trim();
        
        if (
            name.isBlank() || type.isBlank() ||
            dateTime == null || location.isBlank() ||
            clientName.isBlank() || clientPhone.isBlank()
        ) {
            errorMessages.add("Полетата за название, тип, дата и час, локация, име и телефон на клиент са задължителни");
        }
        
        if (!clientPhone.isBlank() && !clientPhone.matches("^\\+\\d(\\d|\\s)+$")) {
            errorMessages.add("Невалиден формат на телефонния номер на клиента.");
        }
        
        if (!clientEmail.isBlank() && !clientEmail.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
            errorMessages.add("Невалиден имейл адрес на клиента.");
        }
        
        if (price < 0) {
            errorMessages.add("Невалидна цена.");
        }
        
        return errorMessages;
    }
}