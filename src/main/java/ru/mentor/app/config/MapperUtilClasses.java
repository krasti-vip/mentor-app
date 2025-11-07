package ru.mentor.app.config;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mentor.app.dto.classes.ClassesDto;
import ru.mentor.app.dto.classes.ClassesDtoCreate;
import ru.mentor.app.entity.Classes;
import ru.mentor.app.entity.Teacher;
import ru.mentor.app.entity.User;
import ru.mentor.app.repository.TeacherRepository;
import ru.mentor.app.repository.UserRepository;

@Component
@RequiredArgsConstructor
public class MapperUtilClasses {

    private final UserRepository userRepository;

    private final TeacherRepository teacherRepository;

    public Classes toEntity(ClassesDtoCreate classesDtoCreate) {
        return Classes.builder()
                .timeWork(classesDtoCreate.getTimeWork())
                .status(classesDtoCreate.getStatus())
                .timeStart(classesDtoCreate.getTimeStart())
                .timeEnd(classesDtoCreate.getTimeEnd())
                .user(getUser(classesDtoCreate))
                .teacher(getTeacher(classesDtoCreate))
                .build();
    }

    public ClassesDto toDto(Classes classes) {
        return ClassesDto.builder()
                .id(classes.getId())
                .timeWork(classes.getTimeWork())
                .status(classes.getStatus())
                .startTime(classes.getTimeStart())
                .endTime(classes.getTimeEnd())
                .userId(classes.getUser().getId())
                .teacherId(classes.getTeacher().getId())
                .build();
    }

    private User getUser(ClassesDtoCreate classesDtoCreate) {
        return userRepository.findById(classesDtoCreate.getUserId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "User not found with id: " + classesDtoCreate.getUserId()));
    }

    private Teacher getTeacher(ClassesDtoCreate classesDtoCreate) {
        return teacherRepository.findById(classesDtoCreate.getTeacherId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Teacher not found with id: " + classesDtoCreate.getTeacherId()));
    }
}
