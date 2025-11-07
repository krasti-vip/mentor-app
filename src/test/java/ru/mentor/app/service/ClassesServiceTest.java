package ru.mentor.app.service;

import jakarta.persistence.EntityNotFoundException;
import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.springframework.test.context.junit.jupiter.SpringExtension;
import ru.mentor.app.entity.Classes;
import ru.mentor.app.entity.Teacher;
import ru.mentor.app.entity.User;
import ru.mentor.app.repository.ClassesRepository;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
class ClassesServiceTest {

    @Mock
    private ClassesRepository classesRepository;

    @InjectMocks
    private ClassesService classesService;

    LocalDateTime startTime = LocalDateTime.of(2025, 7, 2, 10, 0);
    LocalDateTime endTimeLessHour = LocalDateTime.of(2025, 7, 2, 10, 10);
    LocalDateTime endTimeLessHour2 = LocalDateTime.of(2025, 7, 2, 11, 14);
    LocalDateTime endTimeLessHour3 = LocalDateTime.of(2025, 7, 2, 11, 15);
    LocalDateTime endTimeLessHour4 = LocalDateTime.of(2025, 7, 2, 11, 44);
    LocalDateTime endTimeLessHour5 = LocalDateTime.of(2025, 7, 2, 11, 45);
    LocalDateTime endTimeLessHour6 = LocalDateTime.of(2025, 7, 2, 12, 14);
    LocalDateTime endTimeLessHour7 = LocalDateTime.of(2025, 7, 2, 10, 0);
    LocalDateTime endTimeLessHour8 = null;
    User user = new User();
    Teacher teacher = new Teacher();

    @Test
    @Description(value = "Тест проверяет округление времени прошедшего занятия до полного часа, минимальное занятие в 1 час")
    @DisplayName("Тест timeClasses (округление времени занятия) до минимального часа")
    void timeClassesTest() {

        Classes classes = Classes.builder()
                .id(1)
                .timeWork(startTime)
                .status(true)
                .timeStart(startTime)
                .timeEnd(endTimeLessHour)
                .user(user)
                .teacher(teacher)
                .build();

        Classes classes2 = Classes.builder()
                .id(2)
                .timeWork(startTime)
                .status(true)
                .timeStart(startTime)
                .timeEnd(endTimeLessHour2)
                .user(user)
                .teacher(teacher)
                .build();

        when(classesRepository.findById(1)).thenReturn(Optional.of(classes));
        when(classesRepository.findById(2)).thenReturn(Optional.of(classes2));

        double hour1 = classesService.timeClasses(1);
        double hour2 = classesService.timeClasses(2);
        assertEquals(1, hour1);
        assertEquals(1, hour2);
    }

    @Test
    @Description(value = "Тест проверяет округление до 1,5 часа занятий в большую и меньшую часть")
    @DisplayName("Тест timeClasses (округление времени занятия) до 1,5 часов")
    void timeClassesTest2() {

        Classes classes = Classes.builder()
                .id(1)
                .timeWork(startTime)
                .status(true)
                .timeStart(startTime)
                .timeEnd(endTimeLessHour3)
                .user(user)
                .teacher(teacher)
                .build();

        Classes classes2 = Classes.builder()
                .id(2)
                .timeWork(startTime)
                .status(true)
                .timeStart(startTime)
                .timeEnd(endTimeLessHour4)
                .user(user)
                .teacher(teacher)
                .build();

        when(classesRepository.findById(1)).thenReturn(Optional.of(classes));
        when(classesRepository.findById(2)).thenReturn(Optional.of(classes2));
        double hour1 = classesService.timeClasses(1);
        double hour2 = classesService.timeClasses(2);
        assertEquals(1.5, hour1);
        assertEquals(1.5, hour2);
    }

    @Test
    @Description(value = "Тест проверяет округление до 2 часов занятий в большую и меньшую часть")
    @DisplayName("Тест timeClasses (округление времени занятия) до 2 часов")
    void timeClassesTest3() {

        Classes classes = Classes.builder()
                .id(1)
                .timeWork(startTime)
                .status(true)
                .timeStart(startTime)
                .timeEnd(endTimeLessHour5)
                .user(user)
                .teacher(teacher)
                .build();

        Classes classes2 = Classes.builder()
                .id(2)
                .timeWork(startTime)
                .status(true)
                .timeStart(startTime)
                .timeEnd(endTimeLessHour6)
                .user(user)
                .teacher(teacher)
                .build();

        when(classesRepository.findById(1)).thenReturn(Optional.of(classes));
        when(classesRepository.findById(2)).thenReturn(Optional.of(classes2));
        double hour1 = classesService.timeClasses(1);
        double hour2 = classesService.timeClasses(2);
        assertEquals(2, hour1);
        assertEquals(2, hour2);
    }

    @Test
    @Description(value = "Тест проверяет передачу неверного значения времени, если переда null, а так же окончание занятия" +
            "раньше начала")
    @DisplayName("Тест timeClasses передача неверных параметров")
    void timeClassesTest4() {

        Classes classes = Classes.builder()
                .id(1)
                .timeWork(startTime)
                .status(true)
                .timeStart(startTime)
                .timeEnd(endTimeLessHour7)
                .user(user)
                .teacher(teacher)
                .build();

        Classes classes2 = Classes.builder()
                .id(2)
                .timeWork(startTime)
                .status(true)
                .timeStart(startTime)
                .timeEnd(endTimeLessHour8)
                .user(user)
                .teacher(teacher)
                .build();

        when(classesRepository.findById(1)).thenReturn(Optional.of(classes));
        when(classesRepository.findById(2)).thenReturn(Optional.of(classes2));
        double hour1 = classesService.timeClasses(1);

        assertEquals(1, hour1);
        assertThrows(EntityNotFoundException.class, () -> classesService.timeClasses(2));
    }
}
