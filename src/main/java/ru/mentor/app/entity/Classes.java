package ru.mentor.app.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Comment;

import java.time.LocalDateTime;

@Table(name = "classes")
@ToString(exclude = {"user"})
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Classes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "time_work", nullable = false)
    private LocalDateTime timeWork;

    @Column(name = "status", nullable = false)
    private Boolean status;

    @Column(name = "time_start", nullable = true)
    @Comment("Фактическое время начала занятия, заполняется при старте")
    private LocalDateTime timeStart;

    @Column(name = "time_end", nullable = true)
    @Comment("Фактическое время окончания занятия, заполняется при завершении")
    private LocalDateTime timeEnd;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;
}
