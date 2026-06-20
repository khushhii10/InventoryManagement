package com.example.InventoryManagement.repository;

import com.example.InventoryManagement.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepo extends JpaRepository<Inventory,Long> {

}
