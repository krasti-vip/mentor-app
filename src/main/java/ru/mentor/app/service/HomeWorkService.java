package ru.mentor.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mentor.app.config.MapperUtilHomeWork;
import ru.mentor.app.dto.home_work.HomeWorkDto;
import ru.mentor.app.dto.home_work.HomeWorkDtoCreate;
import ru.mentor.app.entity.HomeWork;
import ru.mentor.app.repository.HomeWorkRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HomeWorkService {

    private final HomeWorkRepository homeWorkRepository;

    private final MapperUtilHomeWork mapperUtilHomeWork;

    private static final String NOT_HOME_WORK = "HomeWork not found";

    @Transactional
    public HomeWorkDto createHomeWork(HomeWorkDtoCreate homeWorkDtoCreate) {
        return mapperUtilHomeWork.toDto(homeWorkRepository.save(mapperUtilHomeWork.toEntity(homeWorkDtoCreate)));
    }

    @Transactional(readOnly = true)
    public HomeWorkDto getHomeWorkById(Integer id) {
        HomeWork homeWork = homeWorkRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(NOT_HOME_WORK));

        return mapperUtilHomeWork.toDto(homeWork);
    }

    @Transactional
    public HomeWorkDto updateById(Integer homeWorkId) {
        HomeWork homeWork = homeWorkRepository.findById(homeWorkId)
                .orElseThrow(() -> new RuntimeException(NOT_HOME_WORK));

        return mapperUtilHomeWork.toDto(homeWorkRepository.save(homeWork));
    }

    @Transactional
    public void deleteHomeWorkById(Integer homeWorkId) {
        homeWorkRepository.deleteById(homeWorkId);
    }

    @Transactional(readOnly = true)
    public List<HomeWorkDto> getAllHomeWork() {
        return ((List<HomeWork>) homeWorkRepository.findAll()).stream()
                .map(mapperUtilHomeWork::toDto)
                .toList();
    }
}
