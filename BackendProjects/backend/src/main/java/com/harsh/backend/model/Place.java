package com.harsh.backend.model;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "place")
public class Place {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name="PlaceID")
    private Integer placeID;
    @Column(name="PlaceName")
    private String placeName;
    @Column(name="DurationReq")
    private int durationReq;
    @Column(name="EntryFee")
    private double entryFee;

    // MANY places belong to ONE city
    @ManyToOne
    @JoinColumn(name = "cityID")   // FK column in place table
    private City city;

    @OneToMany(mappedBy = "place")
    @JsonBackReference
    private List<Placetag> placetags;

    @OneToMany(mappedBy = "place")
    @JsonBackReference
    private List<Placesplan> placesplans;

    public Integer getPlaceID() {
        return placeID;
    }

    public void setPlaceID(Integer placeID) {
        this.placeID = placeID;
    }

    public String getPlaceName() {
        return placeName;
    }

    public void setPlaceName(String placeName) {
        this.placeName = placeName;
    }

    public int getDurationReq() {
        return durationReq;
    }

    public void setDurationReq(int durationReq) {
        this.durationReq = durationReq;
    }

    public double getEntryFee() {
        return entryFee;
    }

    public void setEntryFee(double entryFee) {
        this.entryFee = entryFee;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }
    public List<Placetag> getPlacetags() {
        return placetags;
    }

    public void setPlacetags(List<Placetag> placetags) {
        this.placetags = placetags;
    }

    public List<Placesplan> getPlacesplans() {
        return placesplans;
    }

    public void setPlacesplans(List<Placesplan> placesplans) {
        this.placesplans = placesplans;
    }

}

