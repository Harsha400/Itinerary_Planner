package com.harsh.backend.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "customer")   // <-- replace with your table name
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CustomerID")   // <-- replace with PK column
    private Integer customerid;

    @Column(name = "Name")   // <-- replace
    private String name;

    @Column(name = "Email")   // <-- replace
    private String email;

    @Column(name = "PhoneNum")   // <-- replace
    private String phonenum;

    @OneToMany(mappedBy = "customer")
    @JsonIgnore
    private List<Plan> plans;

    public Integer getCustomerId() {
        return customerid;
    }

    public void setCustomerId(Integer customerid) {
        this.customerid = customerid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNum (){
        return phonenum;
    }

    public void setPhoneNum(String phonenum) {
        this.phonenum = phonenum;
    }

    public List<Plan> getPlans() {
        return plans;
    }

    public void setPlans(List<Plan> plans) {
        this.plans = plans;
    }
}
