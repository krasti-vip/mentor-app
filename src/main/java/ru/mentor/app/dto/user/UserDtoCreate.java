package ru.mentor.app.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDtoCreate {

    private String lastName;

    private String firstName;

    private String email;

    private String password;

    private List<Integer> accessId;
}
