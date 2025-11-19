package fan.company.integrate2database.repositories.db1;

import fan.company.integrate2database.entities.db1.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
