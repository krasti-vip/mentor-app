package ru.mentor.app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.mentor.app.entity.HomeWork;

@Repository
public interface HomeWorkRepository extends CrudRepository<HomeWork, Integer> {
}
