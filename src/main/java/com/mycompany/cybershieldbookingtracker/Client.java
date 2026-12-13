/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cybershieldbookingtracker;

import java.util.*;

/**
 * Client - Represents a company that books CyberShield services.
 *
 * Holds the client's details so a Booking can link to one Client. Fields are
 * private( encapsulation) - other classes must use getters/setters access them.
 *
 * @author Angela Cebekulu
 * @since 2026-12-09
 *
 */
public class Client {

    //Client details
    private String companyName;
    private String contactPerson;
    private String email;
    private int numberOfEmployees;

    /**
     *
     * Creates a new Client with all details. Used when creating a new booking.
     *
     *
     */
    public Client(String companyName, String contactPerson, String email, int numberOfEmployees) {
        this.companyName = companyName;
        this.contactPerson = contactPerson;
        this.email = email;
        this.numberOfEmployees = numberOfEmployees;
    }
//  ------ Getters and Setters -------

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNumberOfEmployees() {
        return numberOfEmployees;
    }

    public void setNumberOfEmployees(int numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }

}
