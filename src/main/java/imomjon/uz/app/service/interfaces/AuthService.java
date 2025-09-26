package imomjon.uz.app.service.interfaces;

import imomjon.uz.app.modules.dtos.req.LoginReq;
import imomjon.uz.app.modules.dtos.req.RegisterReq;
import imomjon.uz.app.modules.dtos.req.UserReq;
import imomjon.uz.app.modules.dtos.res.LoginRes;
import imomjon.uz.app.modules.dtos.res.UserRes;
import org.springframework.web.multipart.MultipartFile;

public interface AuthService {
    LoginRes login(LoginReq loginReq);

    void register(RegisterReq registerReq);

    UserRes updateUser(UserReq userReq, MultipartFile file);
}
