package imomjon.uz.app.modules.entity;

import imomjon.uz.app.modules.base.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Reservation extends BaseEntity {
    private LocalDateTime reservationAt; // Qachon bron qilingan
    private String reservedBy;           // Kim bron qilgan
    private String notes;                // Izoh
    @ManyToOne
    private DiningTable table;
}
