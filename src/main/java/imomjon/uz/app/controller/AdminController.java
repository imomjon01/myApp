package imomjon.uz.app.controller;

import imomjon.uz.app.modules.dtos.req.CategoryReq;
import imomjon.uz.app.modules.dtos.req.ProductReq;
import imomjon.uz.app.modules.dtos.res.CategoryRes;
import imomjon.uz.app.modules.dtos.res.ProductRes;
import imomjon.uz.app.service.interfaces.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static imomjon.uz.app.utiles.ApiConstants.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(API_PATH + API_VERSION + ADMIN)
public class AdminController {
    private final AdminService adminService;

    @PostMapping("/category")
    public ResponseEntity<CategoryRes> addCategory(@ModelAttribute @Validated @RequestBody CategoryReq categoryReq) {
        CategoryRes categoryRes1 = adminService.save(categoryReq);
        return ResponseEntity.ok(categoryRes1);
    }

    @PutMapping("/category/{categoryId}")
    public ResponseEntity<CategoryRes> updateCategory(@PathVariable String categoryId, @ModelAttribute @Validated @RequestBody CategoryReq categoryReq) {
        CategoryRes categoryRes = adminService.updateCategory(categoryId, categoryReq);
        return ResponseEntity.ok(categoryRes);
    }


    @PostMapping("/product/{categoryId}")
    public ResponseEntity<ProductRes> addProduct(@ModelAttribute @Validated @RequestBody ProductReq productReq, @PathVariable String categoryId) {
        ProductRes saved = adminService.saveProduct(productReq, categoryId);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/product/{categoryId}")
    public ResponseEntity<List<ProductRes>> getProduct(@PathVariable String categoryId) {
        List<ProductRes> productResList = adminService.getProduct(categoryId);
        return ResponseEntity.ok(productResList);
    }

    @DeleteMapping("/product/{productId}")
    public ResponseEntity<ProductRes> deleteProduct(@PathVariable String productId) {
        ProductRes productRes = adminService.deleteProduct(productId);
        return ResponseEntity.ok(productRes);
    }

    @PutMapping("/product/{productId}")
    public ResponseEntity<ProductRes> updateProduct(@PathVariable String productId, @ModelAttribute @Validated @RequestBody ProductReq productReq) {
        ProductRes productRes = adminService.updateProduct(productId, productReq);
        return ResponseEntity.ok(productRes);
    }
}
