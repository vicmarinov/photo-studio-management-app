/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author stanimir.lozanov
 */
public class Photographer {
    private int id;
    private String name;
    private String surname;
    private String phone;
    private String email;
    private String town;
    private String address;
    
    public Photographer(
        String name,
        String surname,
        String phone,
        String email,
        String town,
        String address
    ) {
        this.name = name;
        this.surname = surname;
        this.phone = phone;
        this.email = email;
        this.town = town;
        this.address = address;
    }

    public Photographer(
        int id,
        String name,
        String surname,
        String phone,
        String email,
        String town,
        String address
    ) {
        this(name, surname, phone, email, town, address);
        this.id = id;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getTown() { return town; }
    public String getAddress() { return address; }
    
    @Override
    public String toString() {
        return String.join(" ", name, surname);
    }
}