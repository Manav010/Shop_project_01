package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.Instant;

public class InventoryItemDto {
  private Long id;
  private String name;
  private String sku;
  private String brand;
  private String model;
  private String frameType;
  private String material;
  private String color;
  private String size;
  private Boolean prescriptionRequired;
  private String lensType;
  private String supplier;
  private String stockLocation;
  private String barcode;
  private int quantity;
  private BigDecimal costPrice;
  private BigDecimal retailPrice;
  private Instant createdAt;

  public InventoryItemDto() {
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getSku() {
    return sku;
  }

  public void setSku(String sku) {
    this.sku = sku;
  }

  public String getBrand() {
    return brand;
  }

  public void setBrand(String brand) {
    this.brand = brand;
  }

  public String getModel() {
    return model;
  }

  public void setModel(String model) {
    this.model = model;
  }

  public String getFrameType() {
    return frameType;
  }

  public void setFrameType(String frameType) {
    this.frameType = frameType;
  }

  public String getMaterial() {
    return material;
  }

  public void setMaterial(String material) {
    this.material = material;
  }

  public String getColor() {
    return color;
  }

  public void setColor(String color) {
    this.color = color;
  }

  public String getSize() {
    return size;
  }

  public void setSize(String size) {
    this.size = size;
  }

  public Boolean getPrescriptionRequired() {
    return prescriptionRequired;
  }

  public void setPrescriptionRequired(Boolean prescriptionRequired) {
    this.prescriptionRequired = prescriptionRequired;
  }

  public String getLensType() {
    return lensType;
  }

  public void setLensType(String lensType) {
    this.lensType = lensType;
  }

  public String getSupplier() {
    return supplier;
  }

  public void setSupplier(String supplier) {
    this.supplier = supplier;
  }

  public String getStockLocation() {
    return stockLocation;
  }

  public void setStockLocation(String stockLocation) {
    this.stockLocation = stockLocation;
  }

  public String getBarcode() {
    return barcode;
  }

  public void setBarcode(String barcode) {
    this.barcode = barcode;
  }

  public int getQuantity() {
    return quantity;
  }

  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }

  public BigDecimal getCostPrice() {
    return costPrice;
  }

  public void setCostPrice(BigDecimal costPrice) {
    this.costPrice = costPrice;
  }

  public BigDecimal getRetailPrice() {
    return retailPrice;
  }

  public void setRetailPrice(BigDecimal retailPrice) {
    this.retailPrice = retailPrice;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(Instant createdAt) {
    this.createdAt = createdAt;
  }
}