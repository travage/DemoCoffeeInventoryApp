package com.example.demo.controllers;

import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class BuyNowController {
    @Autowired
    private ApplicationContext context;

    @GetMapping("/buyproduct")
    public String buyNow(@RequestParam("productID") int theId) {
        ProductService productService = context.getBean(ProductServiceImpl.class);
        Product product = productService.findById(theId);
        int quantity = product.getInv();

        if (quantity > 0) {
            product.setInv(quantity - 1);
            productService.save(product);
            return "buynowcomplete";
        } else {
            return "buynowfail";
        }


    }
}
