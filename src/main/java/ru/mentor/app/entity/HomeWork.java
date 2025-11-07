package ru.mentor.app.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Table(name = "home_work")
@ToString(exclude = {"user"})
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HomeWork {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "status", nullable = false)
    private Boolean status;

    @Column(name = "data_of_completion", nullable = false)
    private LocalDateTime dateOfCompletion;

    @Column(name = "work", nullable = false)
    private String work;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;
}
