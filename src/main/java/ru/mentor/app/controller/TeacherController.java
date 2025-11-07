package ru.mentor.app.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mentor.app.dto.teacher.TeacherDto;
import ru.mentor.app.dto.teacher.TeacherDtoCreate;
import ru.mentor.app.service.TeacherService;

import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@Slf4j
@RestController
@RequestMapping("/api/v1/teacher")
@AllArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    private static final String TEACHER_NOT_FOUND = "Учитель с ID {} не найден: {}";

    @GetMapping()
    public ResponseEntity<List<TeacherDto>> getAllTeachers() {
        try {
            return ResponseEntity.ok(teacherService.getAllTeacher());
        } catch (DataAccessException e) {
            log.error("Ошибка при запросе учителей из БД: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (Exception e) {
            log.error("Неизвестная ошибка: {}", e.getMessage(), e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherDto> getTeacherById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(teacherService.getTeacherById(id));
        } catch (NoSuchElementException e) {
            log.warn(TEACHER_NOT_FOUND, id, e.toString());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка БД при запросе учителя {}: {}", id, e.toString());
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalArgumentException e) {
            log.warn("Некорректный ID учителя {}: {}", id, e.toString());
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<TeacherDto> createTeacher(@RequestBody TeacherDtoCreate teacherDtoCreate) {
        try {
            return ResponseEntity.ok(teacherService.createTeacher(teacherDtoCreate));
        } catch (Exception e) {
            log.warn("Ошибка при создании учителя {}:", e.getMessage());
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherDto> updateTeacher(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(teacherService.updateTeacherById(id));
        } catch (NoSuchElementException e) {
            log.warn(TEACHER_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("Ошибка при обновлении учителя с ID {}: {}", id, e, e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeacherById(@PathVariable Integer id) {
        try {
            teacherService.deleteTeacher(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            log.warn(TEACHER_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка доступа к данным при удалении учителя {}: {}", id, e.toString(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalStateException e) {
            log.warn("Невозможно удалить учителя {}: {}", id, e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            log.error("Непредвиденная ошибка при удалении учителя {}: {}", id, e.toString(), e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
