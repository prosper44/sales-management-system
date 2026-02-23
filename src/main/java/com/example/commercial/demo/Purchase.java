package com.example.commercial.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "purchases")
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    private int quantityBought;
    private double subTotal;
    private String productName;

    @ManyToOne
    private Sale sale;



    public Purchase() {
    }


    public Purchase(Long id, Product product,String productName, int quantityBought, double subTotal, Sale sale) {
        this.id = id;
        this.product = product;
        this.quantityBought = quantityBought;
        this.subTotal = subTotal;
        this.sale = sale;
        this.productName = productName;
    }

    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Product getProduct() {
        return product;
    }
    public void setProduct(Product product) {
        this.product = product;
    }
    public int getQuantityBought() {
        return quantityBought;
    }
    public void setQuantityBought(int quantityBought) {
        this.quantityBought = quantityBought;
    }
    public double getSubTotal() {
        return subTotal;
    }
    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public Sale getSale()
    {
        return sale;
    }
    public void setSale(Sale sale)
    {
        this.sale = sale;
    }

    public String getProductName()
    {
        return productName;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }
}
