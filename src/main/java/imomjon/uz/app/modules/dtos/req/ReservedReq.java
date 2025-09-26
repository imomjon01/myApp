package imomjon.uz.app.modules.dtos.req;
import lombok.Value;

@Value
public class ReservedReq {
    String reservationAt;  // "2025-09-25T18:30" formatida keladi (ISO 8601)
    String reservedBy;     // Kim bron qilgan
    String notes;          // Izoh
    Long tableId;          // Qaysi stol tanlangan
}

