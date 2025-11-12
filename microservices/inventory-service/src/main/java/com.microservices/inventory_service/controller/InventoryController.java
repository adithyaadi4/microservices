package com.microservices.inventory_service.controller;

import com.microservices.inventory_service.dto.InventoryRequest;
import com.microservices.inventory_service.dto.InventoryResponse1;
import com.microservices.inventory_service.model.Inventory;
import com.microservices.inventory_service.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    @Autowired
    InventoryService inventoryService;
    @PostMapping
    public Inventory storeDetails(@RequestBody InventoryRequest inventoryRequest){
        return inventoryService.storeDetails(inventoryRequest);}

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<InventoryResponse1> inStock(@RequestParam List<String> skuCode){
        System.out.println("Received SKU codes: " + skuCode);
         return inventoryService.isInStock(skuCode);
    }
//    @GetMapping
//    @ResponseStatus(HttpStatus.OK)
//    public List<Inventory> getAllProducts(){
//        return inventoryService.getAllInventory();
//    }
}

