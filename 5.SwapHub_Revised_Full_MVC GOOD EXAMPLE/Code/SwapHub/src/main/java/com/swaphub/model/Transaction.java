package com.swaphub.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Transaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne private User buyer;
    @ManyToOne private User seller;
    @ManyToOne private Product product;

    private Integer creditsExchanged;
    private LocalDateTime createdAt = LocalDateTime.now();
}
