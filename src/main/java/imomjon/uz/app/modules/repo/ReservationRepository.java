package imomjon.uz.app.modules.repo;

import imomjon.uz.app.modules.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findAllByTableIdAndActive(Long tableId, boolean active);
    List<Reservation> findAllByTableIdAndActiveOrderByReservationAtAsc(Long tableId, boolean active);

}
