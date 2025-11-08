package com.restaurant.controller;

import com.restaurant.model.User;
import com.restaurant.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping("/register")
    public User createUser(@RequestBody User user) {
        user.setRola(3);
        return userRepository.save(user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
    }

    @PutMapping
    public User updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User with id " + id + " not found"));
        existingUser.setImie(userDetails.getImie());
        existingUser.setNazwisko(userDetails.getNazwisko());
        existingUser.setEmail(userDetails.getEmail());
        existingUser.setTelefon(userDetails.getTelefon());

        if(currentUserIsAdmin()) {
            existingUser.setRola(userDetails.getRola());
        }
        return userRepository.save(existingUser);
    }

    // Tymczasowa metoda - w przyszłości Spring Security
    private boolean currentUserIsAdmin() {
        return true; // na razie każda zmiana roli przejdzie, później zmienimy
    }
}
