package imomjon.uz.app.component;

import imomjon.uz.app.modules.dtos.res.ProductRes;
import imomjon.uz.app.modules.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductRes toProductRes(Product product) {
        return new ProductRes(product.getId(), product.getName(), product.getPrice(), product.getImage().getId());
    }
}
