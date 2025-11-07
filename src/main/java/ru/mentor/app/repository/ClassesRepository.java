package ru.mentor.app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.mentor.app.entity.Classes;

@Repository
public interface ClassesRepository extends CrudRepository<Classes, Integer> {}
