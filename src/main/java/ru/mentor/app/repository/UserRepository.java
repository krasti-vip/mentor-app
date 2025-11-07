package ru.mentor.app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.mentor.app.entity.User;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {
}
