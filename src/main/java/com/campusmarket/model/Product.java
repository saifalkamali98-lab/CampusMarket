package com.campusmarket.model;

import java.math.BigDecimal;

/** One row of the PRODUCTS table (a listing), plus the seller and category names. */
public class Product {
    private int id;
    private int sellerId;
    private String sellerName;
    private int categoryId;
    private String categoryName;
    private String title;
    private String description;
    private BigDecimal price;
    private String itemCondition;
    private String status;    // PENDING, AVAILABLE, SOLD, REJECTED

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getSellerId() { return sellerId; }
    public void setSellerId(int sellerId) { this.sellerId = sellerId; }
    public String getSellerName() { return sellerName; }
    public void setSellerName(String sellerName) { this.sellerName = sellerName; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getItemCondition() { return itemCondition; }
    public void setItemCondition(String itemCondition) { this.itemCondition = itemCondition; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
