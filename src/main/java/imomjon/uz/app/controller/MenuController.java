package imomjon.uz.app.controller;

import imomjon.uz.app.modules.dtos.res.CategoryRes;

import imomjon.uz.app.service.interfaces.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static imomjon.uz.app.utiles.ApiConstants.API_PATH;
import static imomjon.uz.app.utiles.ApiConstants.API_VERSION;

@RestController
@RequiredArgsConstructor
@RequestMapping(API_PATH + API_VERSION + "/menu")
public class MenuController {
    private final MenuService menuService;

    @GetMapping
    public ResponseEntity<List<CategoryRes>> getMenu() {
        List<CategoryRes> categoryRes = menuService.getAll();
        return ResponseEntity.ok(categoryRes);
    }
}
