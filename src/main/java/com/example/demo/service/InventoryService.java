// filepath: d:\shop_pro_1\src\main\java\com\example\demo\service\InventoryService.java
package com.example.demo.service;

import com.example.demo.dto.InventoryItemDto;
import java.util.List;

public interface InventoryService {
  List<InventoryItemDto> findAll();

  InventoryItemDto findById(Long id);

  InventoryItemDto create(InventoryItemDto dto);

  InventoryItemDto update(Long id, InventoryItemDto dto);

  void delete(Long id);

  // added for controller usage
  List<InventoryItemDto> search(String brand, String frameType, Boolean prescriptionRequired);

  InventoryItemDto adjustQuantity(Long id, int delta);
}
