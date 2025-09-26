package imomjon.uz.app.modules.dtos.res;

import lombok.Value;

@Value
public class OrderItemRes {
    Long id;
    String productName;
    Integer quantity;
    Integer price;
    Long totalPrice;
}
