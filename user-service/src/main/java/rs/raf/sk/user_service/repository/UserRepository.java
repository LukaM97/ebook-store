package rs.raf.sk.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rs.raf.sk.user_service.models.Role;
import rs.raf.sk.user_service.models.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(Role role);
    Optional<User> findByUserName(String username);
    Optional<User> findByUserNameAndPassword(String username, String password);
    List<User> findByNumOfDownloadedBooks(int bookNum);
}
