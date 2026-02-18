
package com.example.retailorder.model;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="order_items")
public class OrderItem{

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

@ManyToOne
@JoinColumn(name="order_id")
private Order order;

@ManyToOne
@JoinColumn(name="product_id")
private Product product;

private int quantity;

@Column(name="unit_price")
private BigDecimal unitPrice;

@Column(name="line_total")
private BigDecimal lineTotal;

public OrderItem(){}

public Long getId(){return id;}
public void setId(Long id){this.id=id;}

public Order getOrder(){return order;}
public void setOrder(Order o){order=o;}

public Product getProduct(){return product;}
public void setProduct(Product p){product=p;}

public int getQuantity(){return quantity;}
public void setQuantity(int q){quantity=q;}

public BigDecimal getUnitPrice(){return unitPrice;}
public void setUnitPrice(BigDecimal p){unitPrice=p;}

public BigDecimal getLineTotal(){return lineTotal;}
public void setLineTotal(BigDecimal l){lineTotal=l;}
}
