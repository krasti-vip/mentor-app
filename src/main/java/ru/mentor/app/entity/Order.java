package ru.mentor.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "order")
@ToString(exclude = {"user"})
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "cheque", nullable = false)
    private String cheque;
}
