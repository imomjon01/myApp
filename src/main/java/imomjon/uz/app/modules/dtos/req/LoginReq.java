package imomjon.uz.app.modules.dtos.req;

import lombok.Value;

@Value
public class LoginReq {
    String phoneNumber;
    String password;
}
