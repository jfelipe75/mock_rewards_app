package com.rewardsapp.catalog;

import jakarta.persistence.*;

@Entity
@Table(name = "catalog")
public class Catalog {
    @Id
    @SequenceGenerator(name = "account_sequence",
            sequenceName = "account_sequence",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "account_sequence")

    @Column(nullable = false, unique = true)
    private long itemId;
    @Column(nullable = false)
    private String itemName;
    @Column(nullable = false)
    private double price;

    public Catalog( String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
    }

    public Catalog() {

    }

    public long getItemId() {
        return itemId;
    }

    public void setItemId(long itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
