package imomjon.uz.app.modules.dtos.res;

import lombok.Value;

import java.util.List;

@Value
public class OrderRes {
    Long id;
    Boolean paid;
    String tableName;
    Long totalPrice;
    List<OrderItemRes> orderItems;
}
