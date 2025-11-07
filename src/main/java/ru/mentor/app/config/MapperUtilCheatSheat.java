package ru.mentor.app.config;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mentor.app.dto.cheat_sheat.CheatSheatDto;
import ru.mentor.app.dto.cheat_sheat.CheatSheatDtoCreate;
import ru.mentor.app.entity.CheatSheat;
import ru.mentor.app.entity.User;
import ru.mentor.app.repository.UserRepository;

@Component
@RequiredArgsConstructor
public class MapperUtilCheatSheat {

    private final UserRepository userRepository;

    public CheatSheat toEntity(CheatSheatDtoCreate cheatSheatDtoCreate) {
        return CheatSheat.builder()
                .title(cheatSheatDtoCreate.getTitle())
                .content(cheatSheatDtoCreate.getContent())
                .user(getUser(cheatSheatDtoCreate))
                .build();
    }

    public CheatSheatDto toDto(CheatSheat cheatSheat) {
        return CheatSheatDto.builder()
                .id(cheatSheat.getId())
                .title(cheatSheat.getTitle())
                .content(cheatSheat.getContent())
                .userId(cheatSheat.getUser().getId())
                .build();
    }

    private User getUser(CheatSheatDtoCreate cheatSheatDtoCreate) {
        return userRepository.findById(cheatSheatDtoCreate.getUserId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "User not found with id: " + cheatSheatDtoCreate.getUserId()));
    }
}
