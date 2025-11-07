package ru.mentor.app.config;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mentor.app.dto.access.AccessDto;
import ru.mentor.app.dto.access.AccessDtoCreate;
import ru.mentor.app.entity.Access;
import ru.mentor.app.entity.Teacher;
import ru.mentor.app.entity.User;
import ru.mentor.app.repository.AccessRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MapperUtilAccess {

    private final AccessRepository accessRepository;

    public Access toEntity(AccessDtoCreate accessDtoCreate) {
        return Access.builder()
                .roleAccess(accessDtoCreate.getRoleAccess())
                .users(List.of())
                .teachers(List.of())
                .build();
    }

    public AccessDto toDto(Access access) {
        return AccessDto.builder()
                .id(access.getId())
                .roleAccess(access.getRoleAccess())
                .userIds(userIds(access.getId()))
                .teacherIds(teacherIds(access.getId()))
                .build();
    }

    private List<Integer> userIds(Integer accessId) {
        return accessRepository.findById(accessId)
                .map(Access::getUsers)
                .orElse(List.of())
                .stream()
                .map(User::getId)
                .toList();
    }

    private List<Integer> teacherIds(Integer accessId) {
        return accessRepository.findById(accessId)
                .map(Access::getTeachers)
                .orElse(List.of())
                .stream()
                .map(Teacher::getId)
                .toList();
    }
}
