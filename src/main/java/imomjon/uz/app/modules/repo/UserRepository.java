package imomjon.uz.app.modules.repo;

import imomjon.uz.app.modules.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
  User findByPhoneNumber(String phoneNumber);
}