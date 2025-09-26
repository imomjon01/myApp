package imomjon.uz.app.service.interfaces;

import imomjon.uz.app.modules.dtos.res.CategoryRes;

import java.util.List;

public interface MenuService {
    List<CategoryRes> getAll();
}
