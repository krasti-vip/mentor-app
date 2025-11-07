package ru.mentor.app.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mentor.app.config.MapperUtilClasses;
import ru.mentor.app.dto.cheat_sheat.CheatSheatDto;
import ru.mentor.app.dto.cheat_sheat.CheatSheatDtoCreate;
import ru.mentor.app.dto.classes.ClassesDto;
import ru.mentor.app.dto.classes.ClassesDtoCreate;
import ru.mentor.app.entity.CheatSheat;
import ru.mentor.app.entity.Classes;
import ru.mentor.app.repository.ClassesRepository;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClassesService {

    private final ClassesRepository repository;

    private static final int MIN_PAID_HOURS = 1;

    private static final String NOT_CLASSES = "Classes not found";

    private final MapperUtilClasses mapper;

    @Transactional
    public ClassesDto createClasses(ClassesDtoCreate classesDtoCreate) {
        return mapper.toDto(repository.save(mapper.toEntity(classesDtoCreate)));
    }

    @Transactional(readOnly = true)
    public ClassesDto getClassesById(Integer id) {
        Classes classes = repository.findById(id)
                .orElseThrow(() -> new RuntimeException(NOT_CLASSES));

        return mapper.toDto(classes);
    }

    @Transactional
    public ClassesDto updateById(Integer classesId) {
        Classes classes = repository.findById(classesId)
                .orElseThrow(() -> new RuntimeException(NOT_CLASSES));

        return mapper.toDto(repository.save(classes));
    }

    @Transactional
    public void deleteClassesById(Integer classesId) {
        repository.deleteById(classesId);
    }

    @Transactional(readOnly = true)
    public List<ClassesDto> getAllClasses() {
        return ((List<Classes>) repository.findAll()).stream()
                .map(mapper::toDto)
                .toList();
    }

    /**
     * Метод округляет продолжительность занятия до 30 минут в большую или меньшую сторону, зависимости от количества минут,
     * если до 15 минут или до 45 минут в меньшую сторону от 15 и от 45 минут в большую сторону, минимальная продолжительность
     * занятия 1 час (даже если 5 минут или переданы неверные значения(начало занятия позже окончания)), при передаче null
     * в одном из параметров времени выдаст исключение throw new EntityNotFoundException("Time start and end time not found");
     *
     * @param classId
     * @return
     */
    public double timeClasses(int classId) {

        Classes classes = repository.findById(classId)
                .orElseThrow(() -> new EntityNotFoundException("Class not found"));

        if (classes.getTimeStart() == null || classes.getTimeEnd() == null) {
            throw new EntityNotFoundException("Time start and end time not found");
        }

        long durationMinutes = Duration.between(classes.getTimeStart(), classes.getTimeEnd()).toMinutes();

        return roundToNearestHalfHour(durationMinutes);
    }

    private double roundToNearestHalfHour(long totalMinutes) {
        if (totalMinutes <= 60) {
            return MIN_PAID_HOURS;
        }

        long fullHours = totalMinutes / 60;
        long remainingMinutes = totalMinutes % 60;

        if (remainingMinutes <= 14) {
            return fullHours;
        } else if (remainingMinutes <= 44) {
            return fullHours + 0.5;
        } else {
            return fullHours + 1;
        }
    }
}
