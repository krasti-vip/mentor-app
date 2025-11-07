package ru.mentor.app.controller;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mentor.app.dto.cheat_sheat.CheatSheatDto;
import ru.mentor.app.dto.cheat_sheat.CheatSheatDtoCreate;
import ru.mentor.app.dto.classes.ClassesDto;
import ru.mentor.app.dto.classes.ClassesDtoCreate;
import ru.mentor.app.service.ClassesService;

import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/v1/classes")
public class ClassesController {

    private final ClassesService classesService;

    private static final String CLASSES_NOT_FOUND = "Classes с ID {} не найден: {}";

    @GetMapping()
    public ResponseEntity<List<ClassesDto>> getAllCClasses() {
        try {
            return ResponseEntity.ok(classesService.getAllClasses());
        } catch (DataAccessException e) {
            log.error("Ошибка при запросе Classes из БД: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (Exception e) {
            log.error("Неизвестная ошибка: {}", e.getMessage(), e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassesDto> getClassesById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(classesService.getClassesById(id));
        } catch (NoSuchElementException e) {
            log.warn(CLASSES_NOT_FOUND, id, e.toString());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка БД при запросе Classes {}: {}", id, e.toString());
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalArgumentException e) {
            log.warn("Некорректный ID Classes {}: {}", id, e.toString());
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<ClassesDto> createClasses(@RequestBody ClassesDtoCreate classesDtoCreate) {
        try {
            return ResponseEntity.ok(classesService.createClasses(classesDtoCreate));
        } catch (Exception e) {
            log.warn("Ошибка при создании Classes {}:", e.getMessage());
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClassesDto> updateClasses(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(classesService.updateById(id));
        } catch (NoSuchElementException e) {
            log.warn(CLASSES_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("Ошибка при обновлении Classes с ID {}: {}", id, e, e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClasses(@PathVariable Integer id) {
        try {
            classesService.deleteClassesById(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            log.warn(CLASSES_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка доступа к данным при удалении Classes {}: {}", id, e.toString(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalStateException e) {
            log.warn("Невозможно удалить Classes {}: {}", id, e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            log.error("Непредвиденная ошибка при удалении Classes {}: {}", id, e.toString(), e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
