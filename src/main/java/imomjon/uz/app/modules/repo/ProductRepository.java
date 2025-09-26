package imomjon.uz.app.modules.repo;

import imomjon.uz.app.modules.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}