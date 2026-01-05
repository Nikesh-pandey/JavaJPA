package com.example.StudentCrud.model;

import jakarta.persistence.*;

@Entity
@Table(name="studentdetails")
public class Studentmodel {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
@Column(nullable = false)
    private  String name;
    @Column(nullable = false)
private int age;
    @Column(nullable = false)
    private String gender;
    @Column(nullable = false)
    private  String city;

    public Studentmodel() {
    }

    public Studentmodel(String name, int age, String gender, String city) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.city = city;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getCity() {
        return city;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
