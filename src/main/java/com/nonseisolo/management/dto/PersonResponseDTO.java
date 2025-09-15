package com.nonseisolo.management.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PersonResponseDTO {

    private Long id;
    private String name;
    private String surname;
    private LocalDate birthday;
    private String citizenship;
    private String taxCode;
    private String phoneNumber;
    private String address;
    private Float contribution;
}