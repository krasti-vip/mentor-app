package ru.mentor.app.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Table(name = "users")
@ToString(exclude = {"orders", "cheatSheats", "homeWorks", "classes"})
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "password", nullable = false)
    private String password; // hash

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "user_access",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "access_id")
    )
    private List<Access> accesses;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<Order> orders;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "id")
    private List<Classes> classes;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "id")
    private List<HomeWork> homeWorks;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "id")
    private List<CheatSheat> cheatSheats;

    @OneToOne(mappedBy = "user")
    private PaymentStatus paymentStatus;
}