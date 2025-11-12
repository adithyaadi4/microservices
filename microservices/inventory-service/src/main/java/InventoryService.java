import com.microservices.inventory_service.dto.InventoryRequest;
import com.microservices.inventory_service.dto.InventoryResponse1;
import com.microservices.inventory_service.model.Inventory;
import com.microservices.inventory_service.repository.InventoryRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class InventoryService {
    @Autowired
    InventoryRepo inventoryRepo;

    public Inventory storeDetails(InventoryRequest inventoryRequest) {
        Inventory inventory = Inventory.builder()
                .skuCode(inventoryRequest.getSkuCode())
                .quantity(inventoryRequest.getQuantity())
                .build();
return inventoryRepo.save(inventory);
    }
    public List<InventoryResponse1> isInStock(List<String> skuCode) {

        return inventoryRepo.findBySkuCodeIn(skuCode).stream()
                .map(inventory ->
                        InventoryResponse1.builder()
                                .skuCode(inventory.getSkuCode())
                                .isInStock(inventory.getQuantity() > 0)
                                .build()
                ).toList();
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepo.findAll();
    }
}
