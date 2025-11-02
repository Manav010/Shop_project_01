// ...existing code...
package com.example.demo.service;

import com.example.demo.dto.InventoryItemDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.InventoryItem;
import com.example.demo.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class InventoryServiceImpl implements InventoryService {

  private final InventoryRepository repo;

  public InventoryServiceImpl(InventoryRepository repo) {
    this.repo = repo;
  }

  private InventoryItemDto toDto(InventoryItem e) {
    InventoryItemDto d = new InventoryItemDto();
    d.setId(e.getId());
    d.setName(e.getName());
    d.setSku(e.getSku());
    d.setBrand(e.getBrand());
    d.setModel(e.getModel());
    d.setFrameType(e.getFrameType());
    d.setMaterial(e.getMaterial());
    d.setColor(e.getColor());
    d.setSize(e.getSize());
    d.setPrescriptionRequired(e.getPrescriptionRequired());
    d.setLensType(e.getLensType());
    d.setSupplier(e.getSupplier());
    d.setStockLocation(e.getStockLocation());
    d.setBarcode(e.getBarcode());
    d.setQuantity(e.getQuantity());
    d.setCostPrice(e.getCostPrice());
    d.setRetailPrice(e.getRetailPrice());
    d.setCreatedAt(e.getCreatedAt());
    return d;
  }

  private InventoryItem toEntity(InventoryItemDto d) {
    InventoryItem e = new InventoryItem();
    e.setName(d.getName());
    e.setSku(d.getSku());
    e.setBrand(d.getBrand());
    e.setModel(d.getModel());
    e.setFrameType(d.getFrameType());
    e.setMaterial(d.getMaterial());
    e.setColor(d.getColor());
    e.setSize(d.getSize());
    e.setPrescriptionRequired(d.getPrescriptionRequired());
    e.setLensType(d.getLensType());
    e.setSupplier(d.getSupplier());
    e.setStockLocation(d.getStockLocation());
    e.setBarcode(d.getBarcode());
    e.setQuantity(d.getQuantity());
    e.setCostPrice(d.getCostPrice());
    e.setRetailPrice(d.getRetailPrice());
    return e;
  }

  @Override
  public List<InventoryItemDto> findAll() {
    return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
  }

  @Override
  public InventoryItemDto findById(Long id) {
    return repo.findById(id).map(this::toDto)
        .orElseThrow(() -> new ResourceNotFoundException("Inventory item not found: " + id));
  }

  @Override
  public InventoryItemDto create(InventoryItemDto dto) {
    InventoryItem entity = toEntity(dto);
    InventoryItem saved = repo.save(entity);
    return toDto(saved);
  }

  @Override
  public InventoryItemDto update(Long id, InventoryItemDto dto) {
    InventoryItem existing = repo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Inventory item not found: " + id));
    existing.setName(dto.getName());
    existing.setSku(dto.getSku());
    existing.setBrand(dto.getBrand());
    existing.setModel(dto.getModel());
    existing.setFrameType(dto.getFrameType());
    existing.setMaterial(dto.getMaterial());
    existing.setColor(dto.getColor());
    existing.setSize(dto.getSize());
    existing.setPrescriptionRequired(dto.getPrescriptionRequired());
    existing.setLensType(dto.getLensType());
    existing.setSupplier(dto.getSupplier());
    existing.setStockLocation(dto.getStockLocation());
    existing.setBarcode(dto.getBarcode());
    existing.setQuantity(dto.getQuantity());
    existing.setCostPrice(dto.getCostPrice());
    existing.setRetailPrice(dto.getRetailPrice());
    InventoryItem saved = repo.save(existing);
    return toDto(saved);
  }

  // --- added implementations ---
  @Override
  public List<InventoryItemDto> search(String brand, String frameType, Boolean prescriptionRequired) {
    return repo.findAll().stream()
        .filter(
            e -> brand == null || (e.getBrand() != null && e.getBrand().toLowerCase().contains(brand.toLowerCase())))
        .filter(e -> frameType == null || (e.getFrameType() != null && e.getFrameType().equalsIgnoreCase(frameType)))
        .filter(e -> prescriptionRequired == null
            || (e.getPrescriptionRequired() != null && e.getPrescriptionRequired().equals(prescriptionRequired)))
        .map(this::toDto)
        .collect(Collectors.toList());
  }

  @Override
  public InventoryItemDto adjustQuantity(Long id, int delta) {
    InventoryItem existing = repo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Inventory item not found: " + id));
    int newQty = existing.getQuantity() + delta;
    if (newQty < 0) {
      throw new IllegalArgumentException("Adjustment would make quantity negative");
    }
    existing.setQuantity(newQty);
    InventoryItem saved = repo.save(existing);
    return toDto(saved);
  }
  // --- end added implementations ---

  @Override
  public void delete(Long id) {
    if (!repo.existsById(id)) {
      throw new ResourceNotFoundException("Inventory item not found: " + id);
    }
    repo.deleteById(id);
  }
}
// ...existing code...