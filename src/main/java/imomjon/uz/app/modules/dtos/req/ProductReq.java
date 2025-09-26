package imomjon.uz.app.modules.dtos.req;

import lombok.Value;
import org.springframework.web.multipart.MultipartFile;

@Value
public class ProductReq {
    String name;
    Integer price;
    MultipartFile image;
}
