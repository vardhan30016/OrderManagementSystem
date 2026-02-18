
package com.example.retailorder.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="products")
public class Product {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

@Column(name="product_code",nullable=false,unique=true)
private String productCode;

@Column(nullable=false)
private String name;

private String description;

@Column(name="unit_price")
private BigDecimal unitPrice;

@Column(name="stock_quantity")
private int stockQuantity;

@ManyToOne
@JoinColumn(name="category_id")
private Category category;

private String brand;

@Column(name="is_active")
private boolean isActive=true;

@Column(name="created_at",updatable=false)
private LocalDateTime createdAt;

@Column(name="updated_at")
private LocalDateTime updatedAt;

public Product(){}

public Long getId(){return id;}
public void setId(Long id){this.id=id;}

public String getProductCode(){return productCode;}
public void setProductCode(String c){productCode=c;}

public String getName(){return name;}
public void setName(String n){name=n;}

public String getDescription(){return description;}
public void setDescription(String d){description=d;}

public BigDecimal getUnitPrice(){return unitPrice;}
public void setUnitPrice(BigDecimal p){unitPrice=p;}

public int getStockQuantity(){return stockQuantity;}
public void setStockQuantity(int q){stockQuantity=q;}

public Category getCategory(){return category;}
public void setCategory(Category c){category=c;}

public String getBrand(){return brand;}
public void setBrand(String b){brand=b;}

public boolean isActive(){return isActive;}
public void setActive(boolean a){isActive=a;}

@PrePersist
public void onCreate(){
createdAt=LocalDateTime.now();
updatedAt=LocalDateTime.now();
}
@PreUpdate
public void onUpdate(){updatedAt=LocalDateTime.now();}
}
