package ru.mentor.app.dto.classes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClassesDtoCreate {

    private LocalDateTime timeWork;

    private Boolean status;

    private LocalDateTime timeStart;

    private LocalDateTime timeEnd;

    private Integer userId;

    private Integer teacherId;
}
