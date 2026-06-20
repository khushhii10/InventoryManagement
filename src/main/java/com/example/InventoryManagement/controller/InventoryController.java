package com.example.InventoryManagement.controller;


import com.example.InventoryManagement.model.Inventory;
import com.example.InventoryManagement.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory/api")

public class InventoryController {
    @Autowired
    private InventoryService service;

    @GetMapping()
    public List<Inventory> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Inventory getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping()
    public Inventory post(@RequestBody Inventory inventory){
        return service.post(inventory);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

    @PutMapping("/{id}")
    public Inventory update(@PathVariable Long id, @RequestBody Inventory inventory){
        return service.update(id, inventory);
    }
}
