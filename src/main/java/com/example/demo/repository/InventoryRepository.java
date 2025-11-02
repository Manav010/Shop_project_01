// filepath: d:\shop_pro_1\src\main\java\com\example\demo\repository\InventoryRepository.java
package com.example.demo.repository;

import com.example.demo.model.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<InventoryItem, Long> {
  Optional<InventoryItem> findBySku(String sku);
}