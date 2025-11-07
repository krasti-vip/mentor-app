package ru.mentor.app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mentor.app.config.MapperUtilAccess;
import ru.mentor.app.dto.access.AccessDto;
import ru.mentor.app.dto.access.AccessDtoCreate;
import ru.mentor.app.entity.Access;
import ru.mentor.app.repository.AccessRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccessService {

    private final AccessRepository accessRepository;

    private final MapperUtilAccess mapper;

    private static final String NOT_ACCESS = "Access not found";

    @Transactional
    public AccessDto createAccess(AccessDtoCreate accessDtoCreate) {
        return mapper.toDto(accessRepository.save(mapper.toEntity(accessDtoCreate)));
    }

    @Transactional(readOnly = true)
    public AccessDto getAccessById(Integer id) {
        Access access = accessRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(NOT_ACCESS));

        return mapper.toDto(access);
    }

    @Transactional
    public AccessDto updateAccessDyId(Integer accessId) {
        Access access = accessRepository.findById(accessId)
                .orElseThrow(() -> new RuntimeException(NOT_ACCESS));

        return mapper.toDto(accessRepository.save(access));
    }

    @Transactional
    public void deleteAccessById(Integer accessId) {
        accessRepository.deleteById(accessId);
    }

    @Transactional(readOnly = true)
    public List<AccessDto> getAllAccess() {
        return ((List<Access>) accessRepository.findAll()).stream()
                .map(mapper::toDto)
                .toList();
    }
}
