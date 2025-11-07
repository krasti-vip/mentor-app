package ru.mentor.app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.mentor.app.entity.Order;

@Repository
public interface OrderRepository extends CrudRepository<Order, Integer> {
}
