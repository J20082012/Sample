package com.swaphub.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(length = 2000) private String description;
    private Double price;
    private String imageUrl;

    @ManyToOne
    private User seller;
}
