package com.tnsif.onlineshopping.Services;


import java.util.ArrayList;
import java.util.List;
import com.tnsif.onlineshopping.entities.*;

public class OrderService {
    private List<Order> orders = new ArrayList<>();

    public void placeOrder(Order order) {
        orders.add(order);
        System.out.println("Order placed successfully!");
    }

    public List<Order> getAllOrders() { return orders; }

    public List<Order> getOrdersByCustomer(Customer customer) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders)
            if (o.getCustomer().equals(customer))
                result.add(o);
        return result;
    }

    public Order getOrderById(int id) {
        for (Order o : orders)
            if (o.getOrderId() == id)
                return o;
        return null;
    }
}
