package ru.mentor.app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.mentor.app.entity.PaymentStatus;

import java.util.Optional;

@Repository
public interface PaymentStatusRepository extends CrudRepository<PaymentStatus, Integer> {

    Optional<PaymentStatus> findByUserId(Integer userId);
}
