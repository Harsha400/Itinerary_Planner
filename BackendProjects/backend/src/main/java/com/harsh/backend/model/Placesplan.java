package com.harsh.backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "placesplan")
public class Placesplan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PlacesPlanID")
    private Integer placesplanid;

    // ---------- FOREIGN KEY ----------
    @ManyToOne
    @JoinColumn(name = "PlaceID")  // <-- actual FK column in your table
    @JsonManagedReference
    private Place place;

    @ManyToOne
    @JoinColumn(name = "DaysPlanID")// <-- actual FK column in your table
    @JsonBackReference
    private Daysplan daysplan;

    public Integer getPlacesPlanId() {
        return placesplanid;
    }

    public void setPlacesPlanId(Integer placesplanid) {
        this.placesplanid = placesplanid;
    }

    public Place getPlace() {
        return place;
    }

    public void setPlace(Place place) {
        this.place = place;
    }

    public Daysplan getDaysplan() {
        return daysplan;
    }

    public void setDaysplan(Daysplan daysplan) {
        this.daysplan = daysplan;
    }
}
