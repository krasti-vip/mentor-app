package ru.mentor.app.dto.home_work;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HomeWorkDtoCreate {

    private Boolean status;

    private LocalDateTime dateOfCompletion;

    private String work;

    private Integer userId;
}
