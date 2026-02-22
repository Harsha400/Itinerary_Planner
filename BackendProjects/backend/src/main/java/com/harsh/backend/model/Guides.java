package com.harsh.backend.model;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "guides")
public class Guides {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "guideid")
        private Integer guideId;

        @Column(name = "guidename")
        private String guideName;

        @Column(name = "phonenum")
        private String phoneNum;

        @Column(name = "email")
        private String email;

        @Column(name = "experience")
        private Integer experience;

        @Column(name = "age")
        private Integer age;

        @Column(name = "languages")
        private String languages;

        @Column(name = "price")
        private Integer price;

        // Foreign key mapping
        @ManyToOne
        @JoinColumn(name = "cityID")
        private City city;

        // getters & setters

    public Integer getGuideId() {
        return guideId;
    }

    public void setGuideId(Integer guideId) {
        this.guideId = guideId;
    }

    public String getGuideName() {
        return guideName;
    }

    public void setGuideName(String guideName) {
        this.guideName = guideName;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }
    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
    public String getLanguages() {
        return languages;
    }

    public void setLanguages(String languages) {
        this.languages = languages;
    }
    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }
    }


