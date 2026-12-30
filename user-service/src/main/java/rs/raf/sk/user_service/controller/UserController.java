package rs.raf.sk.user_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import rs.raf.sk.user_service.dto.TokenRequestDTO;
import rs.raf.sk.user_service.dto.TokenResponseDTO;
import rs.raf.sk.user_service.models.Language;
import rs.raf.sk.user_service.models.Role;
import rs.raf.sk.user_service.models.User;
import rs.raf.sk.user_service.service.UserService;

import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {
    private UserService userService;
    private Role role;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<List<User>> getAllUsers(){
        return new ResponseEntity<>(userService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{role}/role")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<List<User>> getAllUsersByRole(@PathVariable("role") Role role){
        return new ResponseEntity<>(userService.findAllByRole(role), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<User> getUserById(@PathVariable("id") Long id){
        return new ResponseEntity<>(userService.findById(id), HttpStatus.OK);
    }

    @GetMapping("/{username}/username")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<User> getUserByUsername(@PathVariable("username") String username){
        return new ResponseEntity<>(userService.findByUsername(username), HttpStatus.OK);
    }

    @GetMapping("/{id}/book-count")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Integer> getUserNumberOfDownloadedBooks(@PathVariable("id") Long userId){
        return new ResponseEntity<>(userService.getNumOfDownloadedBooks(userId), HttpStatus.OK);
    }

    @GetMapping("/{book-num}/all-users")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<List<User>> getUsersByNumberOfBooks(@PathVariable("book-num") int bookNum){
        return new ResponseEntity<>(userService.findByNumOfDownloadedBooks(bookNum), HttpStatus.OK);
    }

    @PutMapping("/{userId}")
    @PreAuthorize("hasAuthority('ADMIN)")
    public ResponseEntity<User> banUser(@PathVariable("userId") Long userId){
        return new ResponseEntity<>(userService.banUser(userId), HttpStatus.OK);
    }

    @PutMapping("/{userId}/unban")
    @PreAuthorize("hasAuthority('ADMIN)")
    public ResponseEntity<User> unbanUser(@PathVariable("userId") Long userId){
        return new ResponseEntity<>(userService.unbanUser(userId), HttpStatus.OK);
    }

    @PutMapping("/{userId}/language/{languageId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<User> changeLanguage(@PathVariable Long userId, @PathVariable Long languageId){
        return new ResponseEntity<>(userService.changeLanguage(userId, languageId), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody @Valid User user){
        return new ResponseEntity<>(userService.createUser(user), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> login(@RequestBody @Valid TokenRequestDTO req){
        return new ResponseEntity<>(userService.login(req), HttpStatus.OK);
    }

    @PutMapping("/{userId}/edit-user")
    public ResponseEntity<User> editUser(@PathVariable Long userId, @RequestBody @Valid User user){
        return new ResponseEntity<>(userService.editUser(userId, user),HttpStatus.OK);
    }
}
