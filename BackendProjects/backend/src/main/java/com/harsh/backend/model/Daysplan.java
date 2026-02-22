package com.harsh.backend.model;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "daysplan")
public class Daysplan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DaysPlanID")
    private Integer daysplanid;

    @Column(name = "Day")
    private Integer day;

    // ---------- FOREIGN KEY ----------
    @ManyToOne
    @JoinColumn(name = "planID")// <-- actual FK column in your table
    @JsonBackReference
    private Plan plan;

    @OneToMany(mappedBy = "daysplan", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Placesplan> placesplans;

    // ----- GETTERS & SETTERS -----

    public Integer getDaysPlanId() {
        return daysplanid;
    }

    public void setDaysPlanId(Integer daysplanid) {
        this.daysplanid = daysplanid;
    }

    public Integer getDay() {
        return day;
    }

    public void setDay(Integer day) {
        this.day = day;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }

    public List<Placesplan> getPlacesplans() {
        return placesplans;
    }

    public void setPlacesplans(List<Placesplan> placesplans) {
        this.placesplans = placesplans;
    }
}

