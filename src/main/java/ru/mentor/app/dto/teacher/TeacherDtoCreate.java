package ru.mentor.app.dto.teacher;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TeacherDtoCreate {

    private String lastName;

    private String firstName;

    private String email;

    private String password;

    private List<Integer> accessId;
}
