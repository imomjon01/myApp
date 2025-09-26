package imomjon.uz.app.component;

import imomjon.uz.app.modules.dtos.res.CategoryRes;
import imomjon.uz.app.modules.entity.Category;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryMapper {
    public CategoryRes toCategoryRes(Category category) {
        return new CategoryRes(category.getId(), category.getName(), category.getImage().getId());
    }
}
