package ShopBanGiay.example.ShopBanGiay.service;

import ShopBanGiay.example.ShopBanGiay.model.Role;
import ShopBanGiay.example.ShopBanGiay.model.User;
import ShopBanGiay.example.ShopBanGiay.repository.RoleRepository;
import ShopBanGiay.example.ShopBanGiay.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public User registerNewUser(String username, String password, String email) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        user.setRole("USER"); // Satisfy DB NOT NULL constraint

        Optional<Role> userRole = roleRepository.findByName("USER");
        userRole.ifPresent(role -> user.getRoles().add(role));

        return userRepository.save(user);
    }
}
