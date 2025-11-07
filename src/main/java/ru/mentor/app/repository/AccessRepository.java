package ru.mentor.app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.mentor.app.entity.Access;

@Repository
public interface AccessRepository extends CrudRepository<Access, Integer> {
}
