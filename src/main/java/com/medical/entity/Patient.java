package com.medical.entity;

public class Patient {

    private int    id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    // Default constructor - REQUIRED by JSF for form binding
    public Patient() {}

    public Patient(String firstName, String lastName, String email, String phone) {
        this.firstName = firstName;
        this.lastName  = lastName;
        this.email     = email;
        this.phone     = phone;
    }

    // Getters
    public int    getId()        { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public String getEmail()     { return email; }
    public String getPhone()     { return phone; }

    // Setters
    public void setId(int id)            { this.id = id; }
    public void setFirstName(String fn)  { this.firstName = fn; }
    public void setLastName(String ln)   { this.lastName = ln; }
    public void setEmail(String email)   { this.email = email; }
    public void setPhone(String phone)   { this.phone = phone; }

    // Convenience getter used in XHTML: #{patient.fullName}
    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Patient{id=" + id + ", name=" + firstName + " " + lastName + "}";
    }
}
