package imomjon.uz.app.component;

import imomjon.uz.app.modules.dtos.res.OrderItemRes;
import imomjon.uz.app.modules.dtos.res.OrderRes;
import imomjon.uz.app.modules.entity.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {
    public OrderRes toOrderRes(Order order, Long totalPrice, List<OrderItemRes> orderItemResList) {
        return new OrderRes(order.getId(), order.getPaid(), order.getDiningTable().getName(), totalPrice, orderItemResList);
    }
}
