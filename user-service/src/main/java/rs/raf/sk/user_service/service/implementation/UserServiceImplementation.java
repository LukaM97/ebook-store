package rs.raf.sk.user_service.service.implementation;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import rs.raf.sk.user_service.dto.TokenRequestDTO;
import rs.raf.sk.user_service.dto.TokenResponseDTO;
import rs.raf.sk.user_service.exception.NotFoundException;
import rs.raf.sk.user_service.exception.UserBannedException;
import rs.raf.sk.user_service.models.Language;
import rs.raf.sk.user_service.models.Role;
import rs.raf.sk.user_service.models.Status;
import rs.raf.sk.user_service.models.User;
import rs.raf.sk.user_service.repository.LanguageRepository;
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
    private final LanguageRepository languageRepository;
    private final BCryptPasswordEncoder encoder;

    public UserServiceImplementation(TokenService tokenService, UserRepository userRepository, LanguageRepository languageRepository, BCryptPasswordEncoder encoder){
        this.tokenService = tokenService;
        this.userRepository = userRepository;
        this.languageRepository = languageRepository;
        this.encoder = encoder;
    }

    @Override
    public User banUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        user.setStatus(Status.BANNED);
        return user;
    }

    @Override
    public User unbanUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        user.setStatus(Status.OK);
        return user;
    }

    @Override
    public User changeLanguage(Long userId, Long languageId) {
        Language lang = languageRepository.findById(languageId).orElseThrow(() -> new NotFoundException("Language not found."));
        User user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found."));
        user.setChosenLanguage(lang);
        return user;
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
        Optional<User> user = userRepository.findByUserName(username);
        return user.orElseThrow(() -> new NotFoundException(String.format("User with username: %s not found.",username)));
    }

    @Override
    public User findById(Long userId){
        Optional<User> user = userRepository.findById(userId);
        return user.orElseThrow(() -> new NotFoundException("User with that id is not found."));
    }

    @Override
    public List<User> findByNumOfDownloadedBooks(int num) {
        return userRepository.findByNumOfDownloadedBooks(num);
    }

    @Override
    public int getNumOfDownloadedBooks(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User with that id not found."));
        return user.getNumOfDownloadedBooks();
    }

    @Override
    public User createUser(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public TokenResponseDTO login(TokenRequestDTO req){
        User user = userRepository.findByUserName(req.getUserName())
                .orElseThrow(() -> new NotFoundException(String.format("User with username: %s not found.",
                        req.getUserName())));
        if(!encoder.matches(req.getPassword(), user.getPassword()))
            throw new NotFoundException("Wrong password.");
        if(user.getStatus().equals(Status.BANNED))
            throw new UserBannedException(String.format("User %s has been banned.", user.getUserName()));

        Claims claims = Jwts.claims();
        claims.put("userId", user.getId());
        claims.put("role", user.getRole().toString());
        String token = tokenService.generate(claims);
        return new TokenResponseDTO(token);
    }

    @Override
    public User editUser(Long userId, User user){
        User userToEdit = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found."));
        userToEdit.setFirstName(user.getFirstName());
        userToEdit.setLastName(user.getLastName());
        userToEdit.setEmail(user.getEmail());

        return userToEdit;
    }
}
