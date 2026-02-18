
package com.example.retailorder.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="customers")
public class Customer{

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

@Column(unique=true)
private String customerCode;

private String firstName;
private String lastName;

@Column(unique=true)
private String email;

private String phone;
private String address;
private String city;
private String state;
private String pincode;

@Column(name="is_active")
private boolean isActive=true;

@Column(name="created_at",updatable=false)
private LocalDateTime createdAt;

@Column(name="updated_at")
private LocalDateTime updatedAt;

public Customer(){}

public Long getId(){return id;}
public void setId(Long id){this.id=id;}

public String getCustomerCode(){return customerCode;}
public void setCustomerCode(String c){customerCode=c;}

public String getFirstName(){return firstName;}
public void setFirstName(String f){firstName=f;}

public String getLastName(){return lastName;}
public void setLastName(String l){lastName=l;}

public String getEmail(){return email;}
public void setEmail(String e){email=e;}

public String getPhone(){return phone;}
public void setPhone(String p){phone=p;}

public String getAddress(){return address;}
public void setAddress(String a){address=a;}

public String getCity(){return city;}
public void setCity(String c){city=c;}

public String getState(){return state;}
public void setState(String s){state=s;}

public String getPincode(){return pincode;}
public void setPincode(String p){pincode=p;}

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
