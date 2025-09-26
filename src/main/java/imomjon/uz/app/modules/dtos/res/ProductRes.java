package imomjon.uz.app.modules.dtos.res;

import lombok.Value;

@Value
public class ProductRes {
    Long id;
    String name;
    Integer price;
    Long imageId;
}
