package imomjon.uz.app.modules.dtos.res;

import lombok.Value;

import java.util.List;

@Value
public class LoginRes {
    String token;
    String firstName;
    String lastName;
    String email;
    List<String> roles;
    String phoneNumber;
}
