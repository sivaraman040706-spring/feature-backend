package com.Fita.demoboot12pm.Controller;
import com.Fita.demoboot12pm.Model.Products;
import com.Fita.demoboot12pm.Service.Productservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Restcontroller
public class Productcontrol {
    @Autowired
    private Productservice service;

    @GetMapping("/products")
    public List<Products> getAllProducts(){
        return service.getAllProducts();
    }
}
