package ru.mentor.app.dto.access;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccessDto {

    private Integer id;

    private String roleAccess;

    private List<Integer> userIds;

    private List<Integer> teacherIds;
}
