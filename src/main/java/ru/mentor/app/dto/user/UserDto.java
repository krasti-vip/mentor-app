package ru.mentor.app.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {

    private Integer id;

    private String lastName;

    private String firstName;

    private String email;

    private List<Integer> accessId;

    private List<Integer> orderId;

    private List<Integer> classesId;

    private List<Integer> homeWorkId;

    private List<Integer> cheatSheatId;

    private Boolean paymentStatus;
}
