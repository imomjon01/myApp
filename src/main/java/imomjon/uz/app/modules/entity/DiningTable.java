package imomjon.uz.app.modules.entity;

import imomjon.uz.app.modules.base.BaseEntity;
import imomjon.uz.app.modules.entity.enums.TableStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Table(name = "dining_table") // 'table' so'zi reserved, shuning uchun boshqacha nom qo'ydik
public class DiningTable extends BaseEntity {
    private String name;       // Stol nomi
    private Integer capacity;// Necha kishilik
    @Enumerated(EnumType.STRING)
    private TableStatus tableStatus;
}


