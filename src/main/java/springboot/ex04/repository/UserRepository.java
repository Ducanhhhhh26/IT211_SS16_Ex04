package springboot.ex04.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot.ex04.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
