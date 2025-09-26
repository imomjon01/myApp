package imomjon.uz.app.modules.repo;

import imomjon.uz.app.modules.dtos.res.DiningTableRes;
import imomjon.uz.app.modules.entity.DiningTable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DiningTableRepository extends JpaRepository<DiningTable, Long> {

    List<DiningTable> findAllByActive(Boolean active);
}