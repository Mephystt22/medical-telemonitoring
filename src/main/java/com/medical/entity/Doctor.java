package com.medical.entity;

public class Doctor {

    private int    id;
    private String firstName;
    private String lastName;
    private String email;
    private String specialization;

    public Doctor() {}

    public Doctor(String firstName, String lastName, String email, String specialization) {
        this.firstName      = firstName;
        this.lastName       = lastName;
        this.email          = email;
        this.specialization = specialization;
    }

    public int    getId()             { return id; }
    public String getFirstName()      { return firstName; }
    public String getLastName()       { return lastName; }
    public String getEmail()          { return email; }
    public String getSpecialization() { return specialization; }

    public void setId(int id)                    { this.id = id; }
    public void setFirstName(String fn)          { this.firstName = fn; }
    public void setLastName(String ln)           { this.lastName = ln; }
    public void setEmail(String email)           { this.email = email; }
    public void setSpecialization(String spec)   { this.specialization = spec; }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Doctor{id=" + id + ", name=" + firstName + " " + lastName + "}";
    }
}
