package com.example.demo.controller;

import com.example.demo.dto.InventoryItemDto;
import com.example.demo.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/inventory")
@Validated
public class InventoryController {

  private final InventoryService service;

  public InventoryController(InventoryService service) {
    this.service = service;
  }

  // List or search by optional params
  @GetMapping
  public List<InventoryItemDto> list(
      @RequestParam(required = false) String brand,
      @RequestParam(required = false) String frameType,
      @RequestParam(required = false) Boolean prescriptionRequired) {

    if (brand != null || frameType != null || prescriptionRequired != null) {
      return service.search(brand, frameType, prescriptionRequired);
    }
    return service.findAll();
  }

  @GetMapping("/{id}")
  public InventoryItemDto get(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  public ResponseEntity<InventoryItemDto> create(@Valid @RequestBody InventoryItemDto dto) {
    InventoryItemDto created = service.create(dto);
    URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(created.getId())
        .toUri();
    return ResponseEntity.created(uri).body(created);
  }

  @PutMapping("/{id}")
  public InventoryItemDto update(@PathVariable Long id, @Valid @RequestBody InventoryItemDto dto) {
    return service.update(id, dto);
  }

  // Accepts ?delta=5 or ?delta=-3
  @PatchMapping("/{id}/adjust-quantity")
  public InventoryItemDto adjustQuantity(@PathVariable Long id, @RequestParam int delta) {
    return service.adjustQuantity(id, delta);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}