package ru.mentor.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mentor.app.config.MapperUtilTeacher;
import ru.mentor.app.dto.teacher.TeacherDto;
import ru.mentor.app.dto.teacher.TeacherDtoCreate;
import ru.mentor.app.entity.Teacher;
import ru.mentor.app.repository.TeacherRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    private final PasswordEncoder passwordEncoder;

    private final MapperUtilTeacher mapper;

    private static final String NOT_TEACHER = "Teacher not found";

    @Transactional() //не подходит для рид_онли вносит изменения
    public TeacherDto createTeacher(TeacherDtoCreate teacherDtoCreate) {

        Teacher teacher = mapper.toEntity(teacherDtoCreate);
        teacher.setPassword(passwordEncoder.encode(teacherDtoCreate.getPassword()));
        Teacher savedTeacher = teacherRepository.save(teacher);

        return mapper.toDto(savedTeacher);
    }

    @Transactional(readOnly = true)
    public TeacherDto getTeacherById(Integer id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(NOT_TEACHER));

        return mapper.toDto(teacher);
    }

    @Transactional
    public TeacherDto updateTeacherById(Integer id) {
        Teacher existingTeacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(NOT_TEACHER));

        return mapper.toDto(teacherRepository.save(existingTeacher));
    }

    @Transactional()
    public void deleteTeacher(Integer id) {
        teacherRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<TeacherDto> getAllTeacher() {

        return ((List<Teacher>) teacherRepository.findAll()).stream()
                .map(mapper::toDto)
                .toList();
    }
}
