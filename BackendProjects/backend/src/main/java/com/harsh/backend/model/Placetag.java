package com.harsh.backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "placetag")
public class Placetag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TagID")
    private Integer tagid;

    @Column(name = "TagName")
    private String tagname;

    // ---------- FOREIGN KEY ----------
    @ManyToOne
    @JoinColumn(name = "PlaceID")// <-- actual FK column in your table
    @JsonManagedReference
    private Place place;

    public Integer getTagId() {
        return tagid;
    }

    public void setTagId(Integer tagid) {
        this.tagid = tagid;
    }

    public String getTagName() {
        return tagname;
    }

    public void setTagName(String tagname) {
        this.tagname = tagname;
    }

    public Place getPlace() {
        return place;
    }

    public void setPlace(Place place) {
        this.place = place;
    }
}

