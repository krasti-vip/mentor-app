package ru.mentor.app.config;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mentor.app.dto.user.UserDto;
import ru.mentor.app.dto.user.UserDtoCreate;
import ru.mentor.app.entity.*;
import ru.mentor.app.repository.PaymentStatusRepository;
import ru.mentor.app.repository.UserRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MapperUtilUser {

    private final UserRepository userRepository;

    private final PaymentStatusRepository paymentStatusRepository;

    public UserDto toDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .lastName(user.getLastName())
                .firstName(user.getFirstName())
                .email(user.getEmail())
                .accessId(accessIds(user.getId()))
                .orderId(orderIds(user.getId()))
                .classesId(classIds(user.getId()))
                .homeWorkId(homeWorks(user.getId()))
                .cheatSheatId(cheatSheats(user.getId()))
                .paymentStatus(getPaymentStatus(user.getId()))
                .build();
    }

    public User toEntity(UserDtoCreate userDtoCreate) {
        return User.builder()
                .lastName(userDtoCreate.getLastName())
                .firstName(userDtoCreate.getFirstName())
                .email(userDtoCreate.getEmail())
                .password(userDtoCreate.getPassword()) // Хешируется в сервисе !!!!!!!!!!!!!!!!!!!
                .accesses(List.of())
                .orders(List.of())
                .classes(List.of())
                .homeWorks(List.of())
                .cheatSheats(List.of())
                .build();
    }

    private List<Integer> orderIds(Integer userId) {
        return userRepository.findById(userId)
                .map(User::getOrders)
                .orElse(List.of())
                .stream()
                .map(Order::getId)
                .toList();
    }

    private List<Integer> classIds(Integer userId) {
        return userRepository.findById(userId)
                .map(User::getClasses)
                .orElse(List.of())
                .stream()
                .map(Classes::getId)
                .toList();
    }

    private List<Integer> homeWorks(Integer userId) {
        return userRepository.findById(userId)
                .map(User::getHomeWorks)
                .orElse(List.of())
                .stream()
                .map(HomeWork::getId)
                .toList();
    }

    private List<Integer> cheatSheats(Integer userId) {
        return userRepository.findById(userId)
                .map(User::getCheatSheats)
                .orElse(List.of())
                .stream()
                .map(CheatSheat::getId)
                .toList();
    }

    private Boolean getPaymentStatus(Integer userId) {
        return paymentStatusRepository.findByUserId(userId)
                .map(PaymentStatus::getStatus)
                .orElse(false);
    }

    private List<Integer> accessIds(Integer userId) {
        return userRepository.findById(userId)
                .map(User::getAccesses)
                .orElse(List.of())
                .stream()
                .map(Access::getId)
                .toList();
    }
}
