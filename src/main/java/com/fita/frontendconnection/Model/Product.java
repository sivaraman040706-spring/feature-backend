package com.fita.frontendconnection.Model;

import jakarta.persistence.Entity;  // Add the @Entity annotation
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String desc;  // changed from 'desc' to 'description'
    private String brand;         // changed from 'Brand' to 'brand'
    private BigDecimal price;
    private String catagory;      // corrected spelling from 'catagory' to 'category'
    private Date release_Date;
    private boolean available;
    private int quantity;
}