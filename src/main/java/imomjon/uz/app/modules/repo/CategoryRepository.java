package imomjon.uz.app.modules.repo;

import imomjon.uz.app.modules.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}