package ru.mentor.app.config;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mentor.app.dto.teacher.TeacherDto;
import ru.mentor.app.dto.teacher.TeacherDtoCreate;
import ru.mentor.app.entity.Access;
import ru.mentor.app.entity.Classes;
import ru.mentor.app.entity.Teacher;
import ru.mentor.app.repository.TeacherRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MapperUtilTeacher {

    private final TeacherRepository teacherRepository;

    public TeacherDto toDto(Teacher teacher) {
        return TeacherDto.builder()
                .id(teacher.getId())
                .lastName(teacher.getLastName())
                .firstName(teacher.getFirstName())
                .email(teacher.getEmail())
                .accessId(accessIds(teacher.getId()))
                .classesId(classIds(teacher.getId()))
                .build();
    }

    public Teacher toEntity(TeacherDtoCreate teacherDtoCreate) {
        return Teacher.builder()
                .lastName(teacherDtoCreate.getLastName())
                .firstName(teacherDtoCreate.getFirstName())
                .email(teacherDtoCreate.getEmail())
                .password(teacherDtoCreate.getPassword())
                .accesses(List.of())
                .classes(List.of())
                .build();
    }

    private List<Integer> accessIds(Integer userId) {
        return teacherRepository.findById(userId)
                .map(Teacher::getAccesses)
                .orElse(List.of())
                .stream()
                .map(Access::getId)
                .toList();
    }

    private List<Integer> classIds(Integer userId) {
        return teacherRepository.findById(userId)
                .map(Teacher::getClasses)
                .orElse(List.of())
                .stream()
                .map(Classes::getId)
                .toList();
    }
}
