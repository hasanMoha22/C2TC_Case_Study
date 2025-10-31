package com.tnsif.onlineshopping.Services;


import java.util.ArrayList;
import java.util.List;
import com.tnsif.onlineshopping.entities.Product;

public class ProductService {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added successfully!");
    }

    public void removeProduct(int productId) {
        products.removeIf(p -> p.getProductId() == productId);
        System.out.println("Product removed successfully!");
    }

    public List<Product> getAllProducts() { return products; }

    public Product getProductById(int id) {
        for (Product p : products)
            if (p.getProductId() == id)
                return p;
        return null;
    }
}

