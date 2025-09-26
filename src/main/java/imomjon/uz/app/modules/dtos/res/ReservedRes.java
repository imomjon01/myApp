package imomjon.uz.app.modules.dtos.res;
import lombok.Value;

@Value
public class ReservedRes {
    String reservationAt;  // "2025-09-25T18:30" formatida keladi (ISO 8601)
    String reservedBy;     // Kim bron qilgan
    String notes;          // Izoh
}

