package com.development.springbatch.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;

@Data
@Entity
@Table(name="customers2M")
//@Builder
//@AllArgsConstructor
//@NoArgsConstructor
public class CustomerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String companyName;
    private String city;
    private String country;
    private String phoneNumber1;
    private String phoneNumber2;
//    @DateTimeFormat(pattern = "yyyy-MM-dd")
//    private LocalDate subscriptionDate;
    private String subscriptionDate;
    private String website;

}

//"id","customerId","firstName","lastName","email","companyName","city","country","phoneNumber1","phoneNumber2","subscriptionDate","website"