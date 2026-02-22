package com.harsh.backend.model;

import java.math.BigDecimal;

import jakarta.persistence.*;
@Entity
@Table(name = "local_services")
public class Localservices {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "serviceid")
    private Integer serviceId;

     @Column(name = "name")
    private String name;

    //@Column(columnDefinition = "TEXT")
    @Column(name = "address")
    private String address;

     @Column(name = "rating")
    private BigDecimal rating;

     @Column(name = "phone")
    private String phone;

     @Column(name = "website")
    private String website;

    @Column(name = "operating_hours")
    private String operatingHours;

     @Column(name = "type")
    private String type;

    @ManyToOne
    @JoinColumn(name = "CityID", nullable = false)
    private City city;

    // getters & setters
    public Integer getServiceId() {
        return serviceId;
    }

    public void setServiceId(Integer serviceId) {
        this.serviceId = serviceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getOperatingHours() {
        return operatingHours;
    }

    public void setOperatingHours(String operatingHours) {
        this.operatingHours = operatingHours;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }
}
