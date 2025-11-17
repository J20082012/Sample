package com.swaphub.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Review {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 2000) private String content;
    private Integer rating;

    @ManyToOne private User user;
    @ManyToOne private Product product;
}
