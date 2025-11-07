package ru.mentor.app.config;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mentor.app.dto.payment_status.PaymentStatusDto;
import ru.mentor.app.dto.payment_status.PaymentStatusDtoCreate;
import ru.mentor.app.entity.PaymentStatus;
import ru.mentor.app.entity.User;
import ru.mentor.app.repository.UserRepository;

@Component
@RequiredArgsConstructor
public class MapperUtilPaymentStatus {

    private UserRepository userRepository;

    public PaymentStatus toEntity(PaymentStatusDtoCreate paymentStatusDtoCreate) {
        return PaymentStatus.builder()
                .user(getUser(paymentStatusDtoCreate))
                .status(paymentStatusDtoCreate.getStatus())
                .timeBalance(paymentStatusDtoCreate.getTimeBalance())
                .build();
    }

    public PaymentStatusDto toDto(PaymentStatus paymentStatus) {
        return PaymentStatusDto.builder()
                .id(paymentStatus.getId())
                .status(paymentStatus.getStatus())
                .timeBalance(paymentStatus.getTimeBalance())
                .build();
    }

    private User getUser(PaymentStatusDtoCreate paymentStatusDtoCreate) {
        return userRepository.findById(paymentStatusDtoCreate.getUserId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "User not found with id: " + paymentStatusDtoCreate.getUserId()));
    }
}
