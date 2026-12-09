package com.degalicia.nuorderingsystem;

import java.io.Serializable;

public class UserRegistrationData implements Serializable {
    private final String username;
    private final String fullName;
    private final String address;
    private final String email;
    private final String contactNumber;
    private final String password;

    public UserRegistrationData(String username, String fullName, String address, String email, String contactNumber, String password) {
        this.username = username;
        this.fullName = fullName;
        this.address = address;
        this.email = email;
        this.contactNumber = contactNumber;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getPassword() {
        return password;
    }
}