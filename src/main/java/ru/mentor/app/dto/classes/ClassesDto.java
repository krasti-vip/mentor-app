package ru.mentor.app.dto.classes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClassesDto {

    private Integer id;

    private LocalDateTime timeWork;

    private Boolean status;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Integer userId;

    private Integer teacherId;
}
