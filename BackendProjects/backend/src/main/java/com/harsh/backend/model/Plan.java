package com.harsh.backend.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "plan")
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "planID")
    private Integer planid;

    @Column(name = "NumOfDays")
    private Integer numofdays;

    // ---------- FOREIGN KEY ----------
    @ManyToOne
    @JoinColumn(name = "CustomerID")  // <-- actual FK column in your table
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "CityID")  // <-- actual FK column in your table
    private City city;

    @OneToMany(mappedBy = "plan", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Daysplan> daysplans;

    public Integer getPlanId() {
        return planid;
    }

    public void setPlanId(Integer planid) {
        this.planid = planid;
    }

    public Integer getNumOfDays() {
        return numofdays;
    }

    public void setNumOfDays(Integer numofdays) {
        this.numofdays = numofdays;
    }


    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public List<Daysplan> getDaysplans() {
        return daysplans;
    }

    public void setDaysplans(List<Daysplan> daysplans) {
        this.daysplans = daysplans;
    }
}

