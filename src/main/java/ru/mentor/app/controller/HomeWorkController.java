package ru.mentor.app.controller;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mentor.app.dto.home_work.HomeWorkDto;
import ru.mentor.app.dto.home_work.HomeWorkDtoCreate;
import ru.mentor.app.service.HomeWorkService;

import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/v1/home-work")
public class HomeWorkController {

    private final HomeWorkService homeWorkService;

    private static final String HOME_WORK_NOT_FOUND = "HomeWork с ID {} не найден: {}";

    @GetMapping()
    public ResponseEntity<List<HomeWorkDto>> getAllHomeWork() {
        try {
            return ResponseEntity.ok(homeWorkService.getAllHomeWork());
        } catch (DataAccessException e) {
            log.error("Ошибка при запросе HomeWork из БД: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (Exception e) {
            log.error("Неизвестная ошибка: {}", e.getMessage(), e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<HomeWorkDto> getHomeWorkById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(homeWorkService.getHomeWorkById(id));
        } catch (NoSuchElementException e) {
            log.warn(HOME_WORK_NOT_FOUND, id, e.toString());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка БД при запросе HomeWork {}: {}", id, e.toString());
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalArgumentException e) {
            log.warn("Некорректный ID HomeWork {}: {}", id, e.toString());
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<HomeWorkDto> createHomeWork(@RequestBody HomeWorkDtoCreate homeWorkDtoCreate) {
        try {
            return ResponseEntity.ok(homeWorkService.createHomeWork(homeWorkDtoCreate));
        } catch (Exception e) {
            log.warn("Ошибка при создании HomeWork {}:", e.getMessage());
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<HomeWorkDto> updateHomeWork(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(homeWorkService.updateById(id));
        } catch (NoSuchElementException e) {
            log.warn(HOME_WORK_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("Ошибка при обновлении HomeWork с ID {}: {}", id, e, e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHomeWork(@PathVariable Integer id) {
        try {
            homeWorkService.deleteHomeWorkById(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            log.warn(HOME_WORK_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка доступа к данным при удалении HomeWork {}: {}", id, e.toString(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalStateException e) {
            log.warn("Невозможно удалить HomeWork {}: {}", id, e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            log.error("Непредвиденная ошибка при удалении HomeWork {}: {}", id, e.toString(), e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
