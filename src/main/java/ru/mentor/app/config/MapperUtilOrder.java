package ru.mentor.app.config;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mentor.app.dto.order.OrderDto;
import ru.mentor.app.dto.order.OrderDtoCreate;
import ru.mentor.app.entity.Order;
import ru.mentor.app.entity.User;
import ru.mentor.app.repository.UserRepository;

@Component
@RequiredArgsConstructor
public class MapperUtilOrder {

    private final UserRepository userRepository;

    public Order toEntity(OrderDtoCreate orderDtoCreate) {
        return Order.builder()
                .user(getUser(orderDtoCreate))
                .cheque(orderDtoCreate.getCheque())
                .build();
    }

    public OrderDto toDto(Order order) {
        return OrderDto.builder()
                .id(order.getId())
                .userId(order.getUser().getId())
                .cheque(order.getCheque())
                .build();
    }

    private User getUser(OrderDtoCreate orderDtoCreate) {
        return userRepository.findById(orderDtoCreate.getUserId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "User not found with id: " + orderDtoCreate.getUserId()));
    }
}
