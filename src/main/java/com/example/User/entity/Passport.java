package com.example.User.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter

public class Passport {

    @Id
    @GeneratedValue
    private Long id;

    private String number;
    private String country;
}
