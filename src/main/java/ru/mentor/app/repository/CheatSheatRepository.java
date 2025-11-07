package ru.mentor.app.repository;

import org.springframework.data.repository.CrudRepository;
import ru.mentor.app.entity.CheatSheat;

public interface CheatSheatRepository extends CrudRepository<CheatSheat, Integer> {
}
