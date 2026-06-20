package com.example.InventoryManagement.service;

import com.example.InventoryManagement.model.Inventory;
import com.example.InventoryManagement.repository.InventoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {
    @Autowired
    private InventoryRepo repo;

    public List<Inventory> getAll(){
        return repo.findAll();
    }

    public Inventory getById(Long id){
        return repo.findById(id).orElseThrow();
    }

    public Inventory post(Inventory inventory){
        return repo.save(inventory);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }

    public Inventory update(Long id, Inventory invent){
        Inventory pre = repo.findById(id).orElseThrow();
        pre.setName(invent.getName());
        pre.setDetail(invent.getDetail());
        pre.setCost(invent.getCost());
        pre.setQuantity(invent.getQuantity());

        return repo.save(pre);
    }
}
