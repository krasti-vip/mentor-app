package ru.mentor.app.dto.teacher;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TeacherDto {

    private Integer id;

    private String lastName;

    private String firstName;

    private String email;

    private List<Integer> accessId;

    private List<Integer> classesId;
}
