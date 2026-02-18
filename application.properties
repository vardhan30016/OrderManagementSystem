
package com.example.retailorder.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name="orders")
public class Order{

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

@Column(unique=true)
private String orderNumber;

@ManyToOne
@JoinColumn(name="customer_id")
private Customer customer;

private LocalDateTime orderDate;

private String status="PENDING";

private BigDecimal totalAmount=BigDecimal.ZERO;

private String shippingAddress;
private String paymentMode;
private String remarks;

@OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true)
private List<OrderItem> orderItems=new ArrayList<>();

public Order(){}

public Long getId(){return id;}
public void setId(Long id){this.id=id;}

public String getOrderNumber(){return orderNumber;}
public void setOrderNumber(String o){orderNumber=o;}

public Customer getCustomer(){return customer;}
public void setCustomer(Customer c){customer=c;}

public LocalDateTime getOrderDate(){return orderDate;}
public void setOrderDate(LocalDateTime d){orderDate=d;}

public String getStatus(){return status;}
public void setStatus(String s){status=s;}

public BigDecimal getTotalAmount(){return totalAmount;}
public void setTotalAmount(BigDecimal t){totalAmount=t;}

public String getShippingAddress(){return shippingAddress;}
public void setShippingAddress(String a){shippingAddress=a;}

public String getPaymentMode(){return paymentMode;}
public void setPaymentMode(String p){paymentMode=p;}

public String getRemarks(){return remarks;}
public void setRemarks(String r){remarks=r;}

public List<OrderItem> getOrderItems(){return orderItems;}

public void addItem(OrderItem item){
orderItems.add(item);
item.setOrder(this);
}

@PrePersist
public void onCreate(){orderDate=LocalDateTime.now();}
}
