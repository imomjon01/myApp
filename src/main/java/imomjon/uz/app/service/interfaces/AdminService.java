package imomjon.uz.app.service.interfaces;

import imomjon.uz.app.modules.dtos.req.CategoryReq;
import imomjon.uz.app.modules.dtos.req.DiningTableReq;
import imomjon.uz.app.modules.dtos.req.ProductReq;
import imomjon.uz.app.modules.dtos.req.ReservedReq;
import imomjon.uz.app.modules.dtos.res.*;


import java.util.List;

public interface AdminService {
    CategoryRes save(CategoryReq categoryReq);

    List<ProductRes> getProduct(String categoryId);

    ProductRes saveProduct(ProductReq productReq, String categoryId);

    ProductRes deleteProduct(String productId);

    ProductRes updateProduct(String productId, ProductReq productReq);

    CategoryRes updateCategory(String categoryId, CategoryReq categoryReq);

    DiningTableRes createTable(DiningTableReq diningTableReq);

    List<DiningTableRes> getTable();

    DiningTableRes updateTable(String id, DiningTableReq diningTableReq);

    DiningTableRes deleteTable(String id);

    ReservedRes reservedCreate(String tableId, ReservedReq reservedReq);

    List<ReservedRes> getReserved(String tableId);

    OrderRes getOrder(String tableId);

    void orderPay(String tableId);

    OrderRes createOrder(String tableId);

    DiningTableRes getTable(String tableId);
}
