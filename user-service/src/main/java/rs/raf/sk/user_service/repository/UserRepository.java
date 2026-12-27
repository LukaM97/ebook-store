package rs.raf.sk.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.raf.sk.user_service.models.Role;
import rs.raf.sk.user_service.models.User;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(Role role);
}
