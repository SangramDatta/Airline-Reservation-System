package com.example.Airlinebackydemo.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "admin_table")
public class Admin {
    @Id
    @Column(name = "Admin_Name")
    private Long adminName;

    @Column(name = "Airline_Name")
    private String airlineName;

    @Column(name = "Username")
    private String username;

    @Column(name = "Password")
    private String password;

    public Admin() {}

    public Long getAdminName() {
        return adminName;
    }

    public void setAdminName(Long adminName) {
        this.adminName = adminName;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public void setAirlineName(String airlineName) {
        this.airlineName = airlineName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
