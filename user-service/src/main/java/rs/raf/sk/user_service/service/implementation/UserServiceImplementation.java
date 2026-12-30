package rs.raf.sk.user_service.service.implementation;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import rs.raf.sk.user_service.models.Role;
import rs.raf.sk.user_service.models.Status;
import rs.raf.sk.user_service.models.User;
import rs.raf.sk.user_service.repository.UserRepository;
import rs.raf.sk.user_service.security.service.TokenService;
import rs.raf.sk.user_service.service.UserService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserServiceImplementation implements UserService {
    private final TokenService tokenService;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    public UserServiceImplementation(TokenService tokenService, UserRepository userRepository, BCryptPasswordEncoder encoder){
        this.tokenService = tokenService;
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    @Override
    public User createUser(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public User banUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        user.setStatus(Status.BANNED);
        return user;
    }

    @Override
    public User changeLanguage(Long userId, Long languageId) {
        return null;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public List<User> findAllByRole(Role role) {
        return userRepository.findByRole(role);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUserName(username);
    }

    @Override
    public User findById(Long userId){
        Optional<User> user = userRepository.findById(userId);
        return user.orElseThrow();
    }

    @Override
    public List<User> findByNumOfDownloadedBooks(int num) {
        return userRepository.findByNumOfDownloadedBooks(num);
    }

    @Override
    public int getNumOfDownloadedBooks(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(RuntimeException::new);
        return user.getNumOfDownloadedBooks();
    }
}
