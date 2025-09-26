package imomjon.uz.app.component;


import imomjon.uz.app.modules.dtos.res.LoginRes;
import imomjon.uz.app.modules.entity.Roles;
import imomjon.uz.app.modules.entity.User;
import org.springframework.stereotype.Component;


@Component
public class UserMapper {
    public LoginRes toUserRes(String token, User user) {
        return new LoginRes(token, user.getFirstName(), user.getLastName(), user.getEmail(), user.getRoles().stream().map(Roles::getName).toList(), user.getPhoneNumber());
    }
}
