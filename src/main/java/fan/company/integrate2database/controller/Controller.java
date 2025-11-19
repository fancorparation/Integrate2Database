package fan.company.integrate2database.controller;

import fan.company.integrate2database.entities.db1.Product;
import fan.company.integrate2database.entities.db2.Users;
import fan.company.integrate2database.repositories.db1.ProductRepository;
import fan.company.integrate2database.repositories.db2.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class Controller {

    private final ProductRepository productRepository;  // DB1
    private final UserRepository userRepository;        // DB2

    // ===================== PRODUCT (DB1) ===========================
    @PostMapping("/product")
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    @GetMapping("/product")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // ===================== USERS (DB2) ============================
    @PostMapping("/user")
    public Users addUser(@RequestBody Users users) {
        return userRepository.save(users);
    }

    @GetMapping("/user")
    public List<Users> getAllUsers() {
        return userRepository.findAll();
    }
}
