package imomjon.uz.app.controller;

import imomjon.uz.app.modules.dtos.res.OrderRes;
import imomjon.uz.app.service.interfaces.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static imomjon.uz.app.utiles.ApiConstants.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(API_PATH + API_VERSION + ADMIN + ORDER)//api/v1/admin/order
public class AdminOrderController {
    private final AdminService adminService;

    @PostMapping("/create/{tableId}")
    public ResponseEntity<OrderRes> createOrder(@PathVariable String tableId) {
        OrderRes orderRes = adminService.createOrder(tableId);
        return ResponseEntity.ok(orderRes);
    }


    @GetMapping("/{tableId}")
    public ResponseEntity<OrderRes> getOrder(@PathVariable String tableId) {
        OrderRes orderRes = adminService.getOrder(tableId);
        return ResponseEntity.ok(orderRes);
    }

    @PostMapping("/pay/{tableId}")
    public void orderPay(@PathVariable String tableId) {
        adminService.orderPay(tableId);
    }
}
