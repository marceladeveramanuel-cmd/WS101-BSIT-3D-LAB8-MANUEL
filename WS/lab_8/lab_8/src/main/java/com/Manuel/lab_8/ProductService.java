package com.Manuel.lab_8;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public ProductService() {
        // Initialize with some sample products
        products.add(new Product(idCounter.getAndIncrement(), "Laptop", 999.99f));
        products.add(new Product(idCounter.getAndIncrement(), "Mouse", 25.50f));
        products.add(new Product(idCounter.getAndIncrement(), "Keyboard", 75.00f));
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public Product getProductById(int id) {
        return products.stream()
                .filter(product -> product.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Product addProduct(String name, float price) {
        Product newProduct = new Product(idCounter.getAndIncrement(), name, price);
        products.add(newProduct);
        return newProduct;
    }

    public String deleteProductById(int id) {
        boolean removed = products.removeIf(product -> product.id().equals(id));
        if (removed) {
            return "Product with id " + id + " deleted successfully";
        } else {
            return "Product with id " + id + " not found";
        }
    }

    public Product updateProductById(int id, String name, float price) {
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            if (product.id().equals(id)) {
                Product updatedProduct = new Product(id, name, price);
                products.set(i, updatedProduct);
                return updatedProduct;
            }
        }
        return null;
    }
}