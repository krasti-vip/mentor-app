package ru.mentor.app.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Table(name = "access")
@ToString(exclude = {"users"})
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Access {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "role_access", nullable = false)
    private String roleAccess;

    @ManyToMany(mappedBy = "accesses", fetch = FetchType.LAZY)
    private List<User> users;

    @ManyToMany(mappedBy = "accesses", fetch = FetchType.LAZY)
    private List<Teacher> teachers;
}
