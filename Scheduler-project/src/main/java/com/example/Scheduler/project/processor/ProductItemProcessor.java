package com.example.Scheduler.project.processor;

import com.example.Scheduler.project.model.Product;
import org.springframework.batch.item.ItemProcessor;
//import org.springframework.batch.infrastructure.item.ItemProcessor;
//import org.springframework.batch.item.ItemProcessor;

public class ProductItemProcessor implements ItemProcessor<Product, Product> {

    @Override
    public Product process(Product product) {

        product.setPrice(product.getPrice() * 1.1);

        return product;
    }
}