package ru.mentor.app.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mentor.app.dto.access.AccessDto;
import ru.mentor.app.dto.access.AccessDtoCreate;
import ru.mentor.app.service.AccessService;

import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/v1/access")
public class AccessController {

    private final AccessService accessService;

    private static final String ACCESS_NOT_FOUND = "Уровень доступа с ID {} не найден: {}";

    @GetMapping()
    public ResponseEntity<List<AccessDto>> getAllAccesses() {
        try {
            return ResponseEntity.ok(accessService.getAllAccess());
        } catch (DataAccessException e) {
            log.error("Ошибка при запросе доступов из БД: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (Exception e) {
            log.error("Неизвестная ошибка: {}", e.getMessage(), e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccessDto> getAccessById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(accessService.getAccessById(id));
        } catch (NoSuchElementException e) {
            log.warn(ACCESS_NOT_FOUND, id, e.toString());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка БД при запросе доступа {}: {}", id, e.toString());
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalArgumentException e) {
            log.warn("Некорректный ID доступа {}: {}", id, e.toString());
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<AccessDto> createAccess(@RequestBody AccessDtoCreate accessDtoCreate) {
        try {
            return ResponseEntity.ok(accessService.createAccess(accessDtoCreate));
        } catch (Exception e) {
            log.warn("Ошибка при создании доступа {}:", e.getMessage());
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccessDto> updateAccess(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(accessService.updateAccessDyId(id));
        } catch (NoSuchElementException e) {
            log.warn(ACCESS_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("Ошибка при обновлении уровня доступа с ID {}: {}", id, e, e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccess(@PathVariable Integer id) {
        try {
            accessService.deleteAccessById(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            log.warn(ACCESS_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка доступа к данным при удалении уровня доступа {}: {}", id, e.toString(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalStateException e) {
            log.warn("Невозможно удалить уровень доступа {}: {}", id, e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            log.error("Непредвиденная ошибка при удалении уровня доступа {}: {}", id, e.toString(), e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
