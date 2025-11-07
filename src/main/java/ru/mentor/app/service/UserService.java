package ru.mentor.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mentor.app.config.MapperUtilUser;
import ru.mentor.app.dto.user.UserDto;
import ru.mentor.app.dto.user.UserDtoCreate;
import ru.mentor.app.entity.User;
import ru.mentor.app.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final MapperUtilUser mapper;

    private static final String NOT_USER = "User not found";

    @Transactional() //не подходит для рид_онли вносит изменения
    public UserDto createUser(UserDtoCreate userDtoCreate) {

        User user = mapper.toEntity(userDtoCreate);
        user.setPassword(passwordEncoder.encode(userDtoCreate.getPassword()));
        User savedUser = userRepository.save(user);

        return mapper.toDto(savedUser);
    }

    @Transactional(readOnly = true)
    public UserDto getUserById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(NOT_USER));

        return mapper.toDto(user);
    }

    @Transactional
    public UserDto updateUserById(Integer userId) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException(NOT_USER));

        return mapper.toDto(userRepository.save(existingUser));
    }

    @Transactional()
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<UserDto> getAllUsers() {

        return ((List<User>) userRepository.findAll()).stream()
                .map(mapper::toDto)
                .toList();
    }
}
