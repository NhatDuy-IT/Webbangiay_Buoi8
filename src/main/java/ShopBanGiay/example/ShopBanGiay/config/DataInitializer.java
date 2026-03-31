package ShopBanGiay.example.ShopBanGiay.config;

import ShopBanGiay.example.ShopBanGiay.model.Category;
import ShopBanGiay.example.ShopBanGiay.model.Product;
import ShopBanGiay.example.ShopBanGiay.model.Role;
import ShopBanGiay.example.ShopBanGiay.model.User;
import ShopBanGiay.example.ShopBanGiay.repository.CategoryRepository;
import ShopBanGiay.example.ShopBanGiay.repository.ProductRepository;
import ShopBanGiay.example.ShopBanGiay.repository.RoleRepository;
import ShopBanGiay.example.ShopBanGiay.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (roleRepository.count() == 0) {
            Role adminRole = new Role(null, "ADMIN");
            Role userRole = new Role(null, "USER");
            roleRepository.save(adminRole);
            roleRepository.save(userRole);

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setEmail("admin@shopbangiay.com");
            admin.setRole("ADMIN");
            admin.getRoles().add(adminRole);
            userRepository.save(admin);

            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user"));
            user.setEmail("user@shopbangiay.com");
            user.setRole("USER");
            user.getRoles().add(userRole);
            userRepository.save(user);
        }

        if (categoryRepository.count() == 0) {
            Category giayTheThao = new Category(null, "Giày Thể Thao", null);
            Category giayDa = new Category(null, "Giày Da", null);
            categoryRepository.save(giayTheThao);
            categoryRepository.save(giayDa);

            Product sp1 = new Product(null, "Nike Air Max", 2000000.0, "Giày chạy bộ êm ái", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500&q=80", giayTheThao);
            Product sp2 = new Product(null, "Adidas Ultraboost", 2500000.0, "Boost siêu nhẹ", "https://images.unsplash.com/photo-1515955656352-a1fa3ffcd111?w=500&q=80", giayTheThao);
            Product sp3 = new Product(null, "Giày Da Oxford", 1500000.0, "Lịch lãm, sang trọng", "https://images.unsplash.com/photo-1614252339475-531eba401a09?w=500&q=80", giayDa);
            Product sp4 = new Product(null, "Puma Suede", 1200000.0, "Phong cách classic", "https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=500&q=80", giayTheThao);
            Product sp5 = new Product(null, "Vans Old Skool", 900000.0, "Năng động tuổi trẻ", "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?w=500&q=80", giayTheThao);
            Product sp6 = new Product(null, "Converse Chuck Taylor", 850000.0, "Huyền thoại đường phố", "https://images.unsplash.com/photo-1491553895911-0055eca6402d?w=500&q=80", giayTheThao);
            
            productRepository.save(sp1);
            productRepository.save(sp2);
            productRepository.save(sp3);
            productRepository.save(sp4);
            productRepository.save(sp5);
            productRepository.save(sp6);
        }
    }
}
