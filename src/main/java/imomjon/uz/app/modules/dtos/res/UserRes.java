package imomjon.uz.app.modules.dtos.res;

import lombok.Value;

import java.util.List;
@Value
public class UserRes {
    Long id;
    String firstName;
    String lastName;
    String phoneNumber;
    List<String> roles;
}
