package com.Fita.demoboot12pm.Service;

import com.Fita.demoboot12pm.Model.Products;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class Productservice {
    public List<Products> products = new ArrayList<>(Arrays.asList(
            new Products(1,"iphone",50000),
            new Products(2,"samsung",40000),
            new Products(3,"oneplus",30000)
    ));


    public List<Products> getAllProducts() {
        return products;
    }

}
