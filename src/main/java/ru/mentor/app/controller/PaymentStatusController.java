package ru.mentor.app.controller;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mentor.app.dto.payment_status.PaymentStatusDto;
import ru.mentor.app.dto.payment_status.PaymentStatusDtoCreate;
import ru.mentor.app.service.PaymentStatusService;

import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/v1/payment-status")
public class PaymentStatusController {

    private final PaymentStatusService paymentStatusService;

    private static final String PAYMENT_STATUS_NOT_FOUND = "PaymentStatus с ID {} не найден: {}";

    @GetMapping()
    public ResponseEntity<List<PaymentStatusDto>> getAllPaymentStatus() {
        try {
            return ResponseEntity.ok(paymentStatusService.getAllPaymentStatus());
        } catch (DataAccessException e) {
            log.error("Ошибка при запросе PaymentStatus из БД: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (Exception e) {
            log.error("Неизвестная ошибка: {}", e.getMessage(), e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentStatusDto> getPaymentStatusById(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(paymentStatusService.getPaymentStatusById(id));
        } catch (NoSuchElementException e) {
            log.warn(PAYMENT_STATUS_NOT_FOUND, id, e.toString());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка БД при запросе PaymentStatus {}: {}", id, e.toString());
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalArgumentException e) {
            log.warn("Некорректный ID PaymentStatus {}: {}", id, e.toString());
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<PaymentStatusDto> createPaymentStatus(@RequestBody PaymentStatusDtoCreate paymentStatusDtoCreate) {
        try {
            return ResponseEntity.ok(paymentStatusService.createPayment(paymentStatusDtoCreate));
        } catch (Exception e) {
            log.warn("Ошибка при создании PaymentStatus {}:", e.getMessage());
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentStatusDto> updatePaymentStatus(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(paymentStatusService.updateById(id));
        } catch (NoSuchElementException e) {
            log.warn(PAYMENT_STATUS_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            log.error("Ошибка при обновлении PaymentStatus с ID {}: {}", id, e, e);
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaymentStatus(@PathVariable Integer id) {
        try {
            paymentStatusService.deleteOrderById(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            log.warn(PAYMENT_STATUS_NOT_FOUND, id, e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (DataAccessException e) {
            log.error("Ошибка доступа к данным при удалении PaymentStatus {}: {}", id, e.toString(), e);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (IllegalStateException e) {
            log.warn("Невозможно удалить PaymentStatus {}: {}", id, e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            log.error("Непредвиденная ошибка при удалении PaymentStatus {}: {}", id, e.toString(), e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
