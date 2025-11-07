package ru.mentor.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "payment_status")
@ToString(exclude = {"user"})
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PaymentStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "status")
    private Boolean status;

    @Column(name = "time_balance")
    private Double timeBalance;
}
