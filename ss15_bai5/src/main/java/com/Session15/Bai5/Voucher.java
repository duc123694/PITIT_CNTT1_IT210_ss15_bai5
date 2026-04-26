package com.Session15.Bai5;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "vouchers")
@Data
public class Voucher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String code;

    private Integer maxUses;
    private Integer usedCount;

    private LocalDateTime expiryDate;
    private String status;

    @Version
    private Long version;
}
