package imomjon.uz.app.component;

import imomjon.uz.app.modules.dtos.res.OrderItemRes;
import imomjon.uz.app.modules.entity.OrderItem;
import imomjon.uz.app.modules.repo.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderItemMapper {
    private final OrderItemRepository orderItemRepository;

    public List<OrderItemRes> goOrderItems(List<OrderItem> orderItems, Long orderId) {
        return orderItemRepository.findAllByOrderId(orderId).stream()
                .map(item -> new OrderItemRes(
                        item.getId(),
                        item.getProduct().getName(),
                        item.getAmount(),
                        item.getProduct().getPrice(),
                        (long) item.getAmount() * item.getProduct().getPrice()
                ))
                .toList();
    }
}
