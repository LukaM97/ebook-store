package rs.raf.sk.user_service.service;

import rs.raf.sk.user_service.models.Role;
import rs.raf.sk.user_service.models.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User banUser(Long userId);
    User changeLanguage(Long userId, Long languageId);
    List<User> findAll();
    List<User> findAllByRole(Role role);
    User findByUsername(String username);
    User findById(Long id);
    User findByNumOfDownloadedBooks(int num);
    int getNumOfDownloadedBooks(Long userId);
}
