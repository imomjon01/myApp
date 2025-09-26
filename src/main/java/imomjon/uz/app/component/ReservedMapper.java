package imomjon.uz.app.component;

import imomjon.uz.app.modules.dtos.res.ReservedRes;
import imomjon.uz.app.modules.entity.Reservation;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class ReservedMapper {
    public ReservedRes toReservedRes(Reservation reservation) {
        return new ReservedRes(reservation.getReservationAt().toString(), reservation.getReservedBy(), reservation.getNotes());
    }

    public List<ReservedRes> toReservedRes(List<Reservation> reservationList) {
        return reservationList.stream().map(reservation -> new ReservedRes(reservation.getReservationAt().toString(), reservation.getReservedBy(), reservation.getNotes())).toList();
    }
}
