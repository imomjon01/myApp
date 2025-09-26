package imomjon.uz.app.controller;

import imomjon.uz.app.modules.dtos.req.DiningTableReq;
import imomjon.uz.app.modules.dtos.req.ReservedReq;
import imomjon.uz.app.modules.dtos.res.DiningTableRes;
import imomjon.uz.app.modules.dtos.res.ReservedRes;
import imomjon.uz.app.service.interfaces.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static imomjon.uz.app.utiles.ApiConstants.*;

@RestController
@RequiredArgsConstructor

@RequestMapping(API_PATH + API_VERSION + ADMIN + TABLE) // api/v1/admin/table
public class AdminDiningTable {
    private final AdminService adminService;

    @PostMapping
    public ResponseEntity<DiningTableRes> createTable(@RequestBody DiningTableReq diningTableReq) {
        DiningTableRes diningTableRes = adminService.createTable(diningTableReq);
        return ResponseEntity.ok(diningTableRes);
    }

    @GetMapping
    public ResponseEntity<List<DiningTableRes>> getTable() {
        List<DiningTableRes> diningTableRes = adminService.getTable();
        return ResponseEntity.ok(diningTableRes);
    }

    @GetMapping("/{tableId}")
    public ResponseEntity<DiningTableRes> getTableById(@PathVariable String tableId) {
        DiningTableRes diningTableRes = adminService.getTable(tableId);
        return ResponseEntity.ok(diningTableRes);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DiningTableRes> updateTable(@PathVariable String id, @RequestBody DiningTableReq diningTableReq) {
        DiningTableRes diningTableRes = adminService.updateTable(id, diningTableReq);
        return ResponseEntity.ok(diningTableRes);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DiningTableRes> deleteTable(@PathVariable String id) {
        DiningTableRes diningTableRes = adminService.deleteTable(id);
        return ResponseEntity.ok(diningTableRes);
    }

    @PostMapping("/reserved/{tableId}")
    public ResponseEntity<ReservedRes> reserveTableCreate(@PathVariable String tableId, @RequestBody ReservedReq reservedReq) {
        ReservedRes reservedCreate = adminService.reservedCreate(tableId, reservedReq);
        return ResponseEntity.ok(reservedCreate);
    }

    @GetMapping("/reserved/{tableId}")
    public ResponseEntity<List<ReservedRes>> reservedTableGet(@PathVariable String tableId) {
        List<ReservedRes> reservedResList = adminService.getReserved(tableId);
        return ResponseEntity.ok(reservedResList);
    }


}
