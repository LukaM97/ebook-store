package rs.raf.sk.user_service.service;

import rs.raf.sk.user_service.dto.TokenRequestDTO;
import rs.raf.sk.user_service.dto.TokenResponseDTO;
import rs.raf.sk.user_service.models.Language;
import rs.raf.sk.user_service.models.Role;
import rs.raf.sk.user_service.models.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);
    User editUser(Long userId, User user);
    User banUser(Long userId);
    User unbanUser(Long userId);
    User changeLanguage(Long userId, Long languageId);
    List<User> findAll();
    List<User> findAllByRole(Role role);
    User findByUsername(String username);
    User findById(Long id);
    List<User> findByNumOfDownloadedBooks(int bookNum);
    int getNumOfDownloadedBooks(Long userId);
    TokenResponseDTO login(TokenRequestDTO tokenReq);
}
