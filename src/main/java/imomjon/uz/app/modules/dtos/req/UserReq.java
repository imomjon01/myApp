package imomjon.uz.app.modules.dtos.req;

import lombok.Value;

@Value
public class UserReq {

    Long phoneNumber;
    String password;
    String confirmPassword;
    String firstName;
    String lastName;

}
