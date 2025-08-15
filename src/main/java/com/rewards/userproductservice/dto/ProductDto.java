package com.rewards.userproductservice.dto;

import com.rewards.userproductservice.entity.Product;
import lombok.Getter;
import lombok.Setter;


public class ProductDto {

    private Long id;

    private String name;
    private double price;
    private int rewardPointsCost;
    private String vendorName;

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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getRewardPointsCost() {
        return rewardPointsCost;
    }

    public void setRewardPointsCost(int rewardPointsCost) {
        this.rewardPointsCost = rewardPointsCost;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }
    //private long stock;

    public Product toProduct()
    {
        Product product = new Product();
        product.setId(id);
        product.setName(name);
        product.setPrice(price);
        product.setRewardPointsCost(rewardPointsCost);
        product.setVendorName(vendorName);
        //product.setStock(stock);

        return product;
    }
}
