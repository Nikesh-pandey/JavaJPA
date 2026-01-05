package com.example.StudentCrud.Dto;

public class studentResponseDTO {
    private long id;
    private String name;
    private int age;
    private String gender;
    private String city;

    public studentResponseDTO(long id, String name, int age, String gender, String city) {
        this.id = id;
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
}
