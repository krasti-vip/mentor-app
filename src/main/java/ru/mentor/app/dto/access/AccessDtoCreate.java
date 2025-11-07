package ru.mentor.app.dto.access;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccessDtoCreate {

    private String roleAccess;
}
