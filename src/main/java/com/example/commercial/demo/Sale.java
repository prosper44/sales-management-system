package com.example.commercial.demo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "sales")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double totalAmount;
    private int quantityBought;

    @ManyToOne
    private Customer customer;

   

    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL)
    private List<Purchase> purchases = new ArrayList<>();



    public Sale() {
    }



    public Sale(Long id, double totalAmount, int quantityBought, Customer customer, List<Purchase> purchases) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.quantityBought = quantityBought;
        this.customer = customer;
        this.purchases = purchases;
        
    }



    public Long getId() {
        return id;
    }

    

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public int getQuantityBought() {
        return quantityBought;
    }

    public void setQuantityBought(int quantityBought) {
        this.quantityBought = quantityBought;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Purchase> getPurchases() {
        return purchases;
    }

    public void setPurchases(List<Purchase> purchases) {
        this.purchases = purchases;
    }

  
}
