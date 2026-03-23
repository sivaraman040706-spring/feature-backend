package com.Fita.demoboot12pm.Model;

public class Products {
    private int prod_id;
    private String name;
    private int price;

    public Products(int prod_id, String name, int price) {
        this.prod_id = prod_id;
        this.name = name;
        this.price = price;
    }

    public int getProd_id() {
        return prod_id;
    }

    public void setProd_id(int prod_id) {
        this.prod_id = prod_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
