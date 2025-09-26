package imomjon.uz.app.service.impl;

import imomjon.uz.app.modules.dtos.res.CategoryRes;
import imomjon.uz.app.modules.repo.CategoryRepository;
import imomjon.uz.app.service.interfaces.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {
    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryRes> getAll() {
        return categoryRepository.findAll().stream().map(category -> new CategoryRes(category.getId(), category.getName(), category.getImage().getId())).toList();
    }
}
