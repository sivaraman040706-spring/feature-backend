package com.fita.frontendconnection.Controller;

import com.fita.frontendconnection.Model.Product;
import com.fita.frontendconnection.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {


    @Autowired
    private ProductService service;


    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }

    @GetMapping("products/{id}")
    public Product  getProduct(@PathVariable int id){
        return service.getProductById(id);
    }


}

