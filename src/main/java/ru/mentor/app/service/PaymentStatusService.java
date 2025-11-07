package ru.mentor.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mentor.app.config.MapperUtilPaymentStatus;
import ru.mentor.app.dto.payment_status.PaymentStatusDto;
import ru.mentor.app.dto.payment_status.PaymentStatusDtoCreate;
import ru.mentor.app.entity.PaymentStatus;
import ru.mentor.app.repository.PaymentStatusRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentStatusService {

    private final PaymentStatusRepository paymentStatusRepository;

    private final MapperUtilPaymentStatus mapperUtilPaymentStatus;

    private static final String NOT_PAYMENT_STATUS = "PaymentStatus not found";

    @Transactional
    public PaymentStatusDto createPayment(PaymentStatusDtoCreate paymentStatusDtoCreate) {
        return mapperUtilPaymentStatus.toDto(paymentStatusRepository
                .save(mapperUtilPaymentStatus.toEntity(paymentStatusDtoCreate)));
    }

    @Transactional(readOnly = true)
    public PaymentStatusDto getPaymentStatusById(Integer id) {
        PaymentStatus paymentStatus = paymentStatusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(NOT_PAYMENT_STATUS));

        return mapperUtilPaymentStatus.toDto(paymentStatus);
    }

    @Transactional
    public PaymentStatusDto updateById(Integer orderId) {
        PaymentStatus paymentStatus = paymentStatusRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException(NOT_PAYMENT_STATUS));

        return mapperUtilPaymentStatus.toDto(paymentStatusRepository.save(paymentStatus));
    }

    @Transactional
    public void deleteOrderById(Integer orderId) {
        paymentStatusRepository.deleteById(orderId);
    }

    @Transactional(readOnly = true)
    public List<PaymentStatusDto> getAllPaymentStatus() {
        return ((List<PaymentStatus>) paymentStatusRepository.findAll()).stream()
                .map(mapperUtilPaymentStatus::toDto)
                .toList();
    }
}
