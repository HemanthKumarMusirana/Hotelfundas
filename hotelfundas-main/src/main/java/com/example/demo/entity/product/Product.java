package com.example.demo.entity.product;

import com.example.demo.entity.common.BaseEntity;
import javax.persistence.*;
import java.math.BigDecimal;  // ← ADD THIS IMPORT

@Entity
@Table(name = "products")
public class Product extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductCategory category;

    // ============ ADD THESE THREE FIELDS ============
    @Column(nullable = false)
    private BigDecimal price;  // ← ADD THIS

    @Column(nullable = false)
    private String unit = "pieces";  // ← ADD THIS

    @Column(nullable = false)
    private boolean isActive = true;  // ← ADD THIS
    // ================================================

    // Existing getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ProductCategory getCategory() { return category; }
    public void setCategory(ProductCategory category) { this.category = category; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    // ============ ADD THESE GETTERS/SETTERS ============
    public BigDecimal getPrice() { return price; }  // ← ADD THIS
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getUnit() { return unit; }  // ← ADD THIS
    public void setUnit(String unit) { this.unit = unit; }

    public boolean isActive() { return isActive; }  // ← ADD THIS
    public void setActive(boolean active) { isActive = active; }
    // ===================================================
}