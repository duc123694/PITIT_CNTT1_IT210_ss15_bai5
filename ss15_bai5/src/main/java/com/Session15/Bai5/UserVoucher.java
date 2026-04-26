package com.Session15.Bai5;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_voucher",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id", "voucher_id"})
        })
@Data
@NoArgsConstructor
public class UserVoucher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "voucher_id", nullable = false)
    private Long voucherId;

    @Column(name = "applied_at")
    private LocalDateTime appliedAt;

    public UserVoucher(Long userId, Long voucherId, LocalDateTime appliedAt) {
        this.userId = userId;
        this.voucherId = voucherId;
        this.appliedAt = appliedAt;
    }
}
