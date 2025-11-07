package ru.mentor.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mentor.app.config.MapperUtilOrder;
import ru.mentor.app.dto.order.OrderDto;
import ru.mentor.app.dto.order.OrderDtoCreate;
import ru.mentor.app.entity.Order;
import ru.mentor.app.repository.OrderRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    private final MapperUtilOrder mapperUtilOrder;

    private static final String NOT_ORDER = "Order not found";

    @Transactional
    public OrderDto createOrder(OrderDtoCreate orderDtoCreate) {
        return mapperUtilOrder.toDto(orderRepository.save(mapperUtilOrder.toEntity(orderDtoCreate)));
    }

    @Transactional(readOnly = true)
    public OrderDto getOrderById(Integer id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(NOT_ORDER));

        return mapperUtilOrder.toDto(order);
    }

    @Transactional
    public OrderDto updateById(Integer orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException(NOT_ORDER));

        return mapperUtilOrder.toDto(orderRepository.save(order));
    }

    @Transactional
    public void deleteOrderById(Integer orderId) {
        orderRepository.deleteById(orderId);
    }

    @Transactional(readOnly = true)
    public List<OrderDto> getAllOrders() {
        return ((List<Order>) orderRepository.findAll()).stream()
                .map(mapperUtilOrder::toDto)
                .toList();
    }
}
