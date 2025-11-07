package ru.mentor.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "cheat_sheat")
@ToString(exclude = {"user"})
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheatSheat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "content", nullable = false)
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
}
