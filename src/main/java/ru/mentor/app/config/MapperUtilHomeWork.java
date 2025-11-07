package ru.mentor.app.config;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mentor.app.dto.home_work.HomeWorkDto;
import ru.mentor.app.dto.home_work.HomeWorkDtoCreate;
import ru.mentor.app.entity.HomeWork;
import ru.mentor.app.entity.User;
import ru.mentor.app.repository.UserRepository;

@Component
@RequiredArgsConstructor
public class MapperUtilHomeWork {

    private final UserRepository userRepository;

    public HomeWork toEntity(HomeWorkDtoCreate homeWorkDtoCreate) {
        return HomeWork.builder()
                .status(homeWorkDtoCreate.getStatus())
                .dateOfCompletion(homeWorkDtoCreate.getDateOfCompletion())
                .work(homeWorkDtoCreate.getWork())
                .user(getUser(homeWorkDtoCreate))
                .build();
    }

    public HomeWorkDto toDto(HomeWork homeWork) {
        return HomeWorkDto.builder()
                .id(homeWork.getId())
                .status(homeWork.getStatus())
                .dateOfCompletion(homeWork.getDateOfCompletion())
                .work(homeWork.getWork())
                .userId(homeWork.getUser().getId())
                .build();
    }

    private User getUser(HomeWorkDtoCreate homeWorkDtoCreate) {
        return userRepository.findById(homeWorkDtoCreate.getUserId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "User not found with id: " + homeWorkDtoCreate.getUserId()));
    }
}
