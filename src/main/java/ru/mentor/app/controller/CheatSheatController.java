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
import ru.mentor.app.service.CheatSheatService;
import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/v1/cheat-sheat")
public class CheatSheatController {

    private final CheatSheatService cheatSheatService;

    private static final String CHEAT_SHEAT_NOT_FOUND = "CheatSheat с ID {} не найден: {}";

    @GetMapping()
    public ResponseEntity<List<CheatSheatDto>> getAllCheatSheat() {
        try {
            return ResponseEntity.ok(cheatSheatService.getAllCheatSheat());
        } catch (DataAccessException e) {
            log.error("Ошибка при запросе CheatSheat из БД: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (Exception e) {
            log.error("Неизвестная ошибка: {}", e.getMessage(), e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CheatSheatDto> getCheatSheatById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(cheatSheatService.getCheatSheatById(id));
        } catch (NoSuchElementException e) {
            log.warn(CHEAT_SHEAT_NOT_FOUND, id, e.toString());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка БД при запросе CheatSheat {}: {}", id, e.toString());
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalArgumentException e) {
            log.warn("Некорректный ID CheatSheat {}: {}", id, e.toString());
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<CheatSheatDto> createCheatSheat(@RequestBody CheatSheatDtoCreate cheatSheatDtoCreate) {
        try {
            return ResponseEntity.ok(cheatSheatService.createCheatSheat(cheatSheatDtoCreate));
        } catch (Exception e) {
            log.warn("Ошибка при создании CheatSheat {}:", e.getMessage());
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CheatSheatDto> updateCheatSheat(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(cheatSheatService.updateById(id));
        } catch (NoSuchElementException e) {
            log.warn(CHEAT_SHEAT_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("Ошибка при обновлении CheatSheat с ID {}: {}", id, e, e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCheatSheat(@PathVariable Integer id) {
        try {
            cheatSheatService.deleteCheatSheatById(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            log.warn(CHEAT_SHEAT_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка доступа к данным при удалении CheatSheat {}: {}", id, e.toString(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalStateException e) {
            log.warn("Невозможно удалить CheatSheat {}: {}", id, e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            log.error("Непредвиденная ошибка при удалении CheatSheat {}: {}", id, e.toString(), e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
