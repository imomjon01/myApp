package imomjon.uz.app.component;

import imomjon.uz.app.modules.dtos.res.DiningTableRes;
import imomjon.uz.app.modules.entity.DiningTable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DiningTableMapper {
    public DiningTableRes toDiningTableRes(DiningTable diningTable) {
        return new DiningTableRes(diningTable.getId(), diningTable.getName(), diningTable.getCapacity(),String.valueOf(diningTable.getActive()));
    }
    public List<DiningTableRes> toDiningTableResList(List<DiningTable> diningTables) {
        return diningTables.stream().map(diningTable -> new DiningTableRes(diningTable.getId(), diningTable.getName(),diningTable.getCapacity(),diningTable.getTableStatus().name())).toList();
    }
}
