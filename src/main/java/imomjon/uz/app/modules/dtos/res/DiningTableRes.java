package imomjon.uz.app.modules.dtos.res;

import lombok.Value;

@Value
public class DiningTableRes {
    Long id;
    String name;
    Integer capacity;
    String status;
}
