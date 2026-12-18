/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.util.Date;

/**
 *
 * @author stanimir.lozanov
 */
public class Photoshoot {
    private int id;
    private String name;
    private String type;
    private Date dateTime;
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
        int id,
        String name,
        String type,
        Date dateTime,
        String location,
        String clientName,
        String clientPhone,
        String clientEmail,
        String clientTown,
        String clientAddress,
        double price,
        boolean isPaid,
        boolean isCompleted,
        Photographer photographer,
        String notes
    ) {
        this.id = id;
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

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public Date getDateTime() { return dateTime; }
    public String getLocation() { return location; }
    public String getClientName() { return clientName; }
    public String getClientPhone() { return clientPhone; }
    public String getClientEmail() { return clientEmail; }
    public String getClientTown() { return clientTown; }
    public String getClientAddress() { return clientAddress; }
    public double getPrice() { return price; }
    public boolean isIsPaid() { return isPaid; }
    public boolean isIsCompleted() { return isCompleted; }
    public Photographer getPhotographer() { return photographer; }
    public String getNotes() { return notes; }
    
    @Override
    public String toString () {
        return name + " " + "(" + type + ")";
    }
}