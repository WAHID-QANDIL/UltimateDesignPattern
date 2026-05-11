package org.wahid.strategy;

import java.util.List;

public class Recipe {
    private List<Product> items;
    private double total;
    private String clientName;

    public Recipe(List<Product> items, String clientName) {
        this.items = items;
        this.clientName = clientName;
    }
    public double getTotal() {
        double total = 0;

        for (Product item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public String getClientName() {
        return clientName;
    }

    public List<Product> getItems() {
        return items;
    }

    @Override
    public String toString() {

        items.forEach(product -> {
            System.out.println(product.toString());
        });
        return "Recipe{" +
                "items=" +
                ", total=" + total +
                ", clientName='" + clientName + '\'' +
                '}';
    }
}
