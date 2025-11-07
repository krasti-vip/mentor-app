package ru.mentor.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mentor.app.config.MapperUtilCheatSheat;
import ru.mentor.app.dto.cheat_sheat.CheatSheatDto;
import ru.mentor.app.dto.cheat_sheat.CheatSheatDtoCreate;
import ru.mentor.app.entity.CheatSheat;
import ru.mentor.app.repository.CheatSheatRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CheatSheatService {

    private final CheatSheatRepository cheatSheatRepository;

    private final MapperUtilCheatSheat mapperUtilCheatSheat;

    private static final String NOT_CHEAT_SHEAT = "CheatSheat not found";

    @Transactional
    public CheatSheatDto createCheatSheat(CheatSheatDtoCreate cheatSheatDtoCreate) {
        return mapperUtilCheatSheat.toDto(cheatSheatRepository.save(mapperUtilCheatSheat.toEntity(cheatSheatDtoCreate)));
    }

    @Transactional(readOnly = true)
    public CheatSheatDto getCheatSheatById(Integer id) {
        CheatSheat cheatSheat = cheatSheatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(NOT_CHEAT_SHEAT));

        return mapperUtilCheatSheat.toDto(cheatSheat);
    }

    @Transactional
    public CheatSheatDto updateById(Integer cheatSheatId) {
        CheatSheat cheatSheat = cheatSheatRepository.findById(cheatSheatId)
                .orElseThrow(() -> new RuntimeException(NOT_CHEAT_SHEAT));

        return mapperUtilCheatSheat.toDto(cheatSheatRepository.save(cheatSheat));
    }

    @Transactional
    public void deleteCheatSheatById(Integer cheatSheatId) {
        cheatSheatRepository.deleteById(cheatSheatId);
    }

    @Transactional(readOnly = true)
    public List<CheatSheatDto> getAllCheatSheat() {
        return ((List<CheatSheat>) cheatSheatRepository.findAll()).stream()
                .map(mapperUtilCheatSheat::toDto)
                .toList();
    }
}
