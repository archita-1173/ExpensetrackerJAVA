package com.example.expensetracker.dto.user;

public class UserResponseDTO {

    private Integer id;
    private String name;
    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UserResponseDTO(String email, Integer id, String name) {
        this.email = email;
        this.id = id;
        this.name = name;
    }
}