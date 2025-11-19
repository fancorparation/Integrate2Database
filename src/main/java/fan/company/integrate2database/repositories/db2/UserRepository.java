package fan.company.integrate2database.repositories.db2;

import fan.company.integrate2database.entities.db2.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users, Long> {
}
