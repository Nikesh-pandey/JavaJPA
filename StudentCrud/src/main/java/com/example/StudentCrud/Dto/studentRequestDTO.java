package com.example.StudentCrud.Dto;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class studentRequestDTO {
@NotBlank(message = "Name is required")
private String name;
@NotNull(message = "Age must be required")
@Min(value = 1 , message = "Age must  be greater than  0")
    private int age;
    @NotBlank(message = "Gender is compulsory")
    private String gender;
    @NotBlank(message = "City is required")
    private String city;

    public studentRequestDTO() {
    }

    public studentRequestDTO(String name, int age, String gender, String city) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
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
