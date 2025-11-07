package ru.mentor.app.dto.home_work;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HomeWorkDto {

    private Integer id;

    private Boolean status;

    private LocalDateTime dateOfCompletion;

    private String work;

    private Integer userId;
}
