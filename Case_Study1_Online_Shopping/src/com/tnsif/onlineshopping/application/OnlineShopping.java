package com.tnsif.onlineshopping.application;

import java.util.*;
import com.tnsif.onlineshopping.entities.*;
import com.tnsif.onlineshopping.Services.*;



public class OnlineShopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductService productService = new ProductService();
        CustomerService customerService = new CustomerService();
        OrderService orderService = new OrderService();
        AdminService adminService = new AdminService();

        while (true) {
            System.out.println("1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                while (true) {
                    System.out.println("Admin Menu:");
                    System.out.println("1. Add Product");
                    System.out.println("2. Remove Product");
                    System.out.println("3. View Products");
                    System.out.println("4. Create Admin");
                    System.out.println("5. View Admins");
                    System.out.println("6. Update Order Status");
                    System.out.println("7. View Orders");
                    System.out.println("8. Return");
                    System.out.print("Choose an option: ");
                    int adminChoice = sc.nextInt();
                    sc.nextLine();

                    if (adminChoice == 1) {
                        System.out.print("Enter Product ID: ");
                        int pid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Product Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Enter Stock Quantity: ");
                        int stock = sc.nextInt();
                        productService.addProduct(new Product(pid, name, price, stock));
                    } else if (adminChoice == 2) {
                        System.out.print("Enter Product ID to remove: ");
                        int pid = sc.nextInt();
                        productService.removeProduct(pid);
                    } else if (adminChoice == 3) {
                        System.out.println("Products:");
                        for (Product p : productService.getAllProducts())
                            System.out.println(p);
                    } else if (adminChoice == 4) {
                        System.out.print("Enter Admin ID: ");
                        int aid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Username: ");
                        String uname = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();
                        adminService.addAdmin(new Admin(aid, uname, email));
                    } else if (adminChoice == 5) {
                        System.out.println("Admins:");
                        for (Admin a : adminService.getAdmins())
                            System.out.println(a);
                    } else if (adminChoice == 6) {
                        System.out.print("Enter Order ID: ");
                        int oid = sc.nextInt();
                        sc.nextLine();
                        Order order = orderService.getOrderById(oid);
                        if (order != null) {
                            System.out.print("Enter new status (Completed/Delivered/Cancelled): ");
                            String status = sc.nextLine();
                            order.setStatus(status);
                        }
                    } else if (adminChoice == 7) {
                        System.out.println("Orders:");
                        for (Order o : orderService.getAllOrders()) {
                            System.out.println("Order ID: " + o.getOrderId() + ", Customer: " +
                                               o.getCustomer().getUsername() + ", Status: " + o.getStatus());
                            for (ProductQuantityPair pq : o.getProducts())
                                System.out.println("  Product: " + pq.getProduct().getName() + ", Quantity: " + pq.getQuantity());
                        }
                    } else if (adminChoice == 8) {
                        System.out.println("Exiting Admin...");
                        break;
                    }
                }
            } else if (choice == 2) {
                while (true) {
                    System.out.println("Customer Menu:");
                    System.out.println("1. Create Customer");
                    System.out.println("2. View Customers");
                    System.out.println("3. Place Order");
                    System.out.println("4. View Orders");
                    System.out.println("5. View Products");
                    System.out.println("6. Return");
                    System.out.print("Choose an option: ");
                    int custChoice = sc.nextInt();
                    sc.nextLine();

                    if (custChoice == 1) {
                        System.out.print("Enter User ID: ");
                        int cid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Username: ");
                        String uname = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter Address: ");
                        String addr = sc.nextLine();
                        customerService.addCustomer(new Customer(cid, uname, email, addr));
                    } else if (custChoice == 2) {
                        System.out.println("Customers:");
                        for (Customer c : customerService.getAllCustomers())
                            System.out.println(c);
                    } else if (custChoice == 3) {
                        System.out.print("Enter Customer ID: ");
                        int cid = sc.nextInt();
                        Customer c = customerService.getCustomerById(cid);
                        if (c == null) {
                            System.out.println("Customer not found!");
                            continue;
                        }

                        List<ProductQuantityPair> list = new ArrayList<>();
                        while (true) {
                            System.out.print("Enter Product ID to add to order (or -1 to complete): ");
                            int pid = sc.nextInt();
                            if (pid == -1)
                                break;
                            Product p = productService.getProductById(pid);
                            if (p == null) {
                                System.out.println("Invalid Product!");
                                continue;
                            }
                            System.out.print("Enter quantity: ");
                            int qty = sc.nextInt();
                            if (qty > p.getStockQuantity()) {
                                System.out.println("Insufficient stock!");
                                continue;
                            }
                            p.setStockQuantity(p.getStockQuantity() - qty);
                            list.add(new ProductQuantityPair(p, qty));
                        }
                        if (!list.isEmpty())
                            orderService.placeOrder(new Order(c, list));
                    } else if (custChoice == 4) {
                        System.out.print("Enter Customer ID: ");
                        int cid = sc.nextInt();
                        Customer c = customerService.getCustomerById(cid);
                        System.out.println("Orders:");
                        for (Order o : orderService.getOrdersByCustomer(c)) {
                            System.out.println("Order ID: " + o.getOrderId() + ", Status: " + o.getStatus());
                            for (ProductQuantityPair pq : o.getProducts())
                                System.out.println("  Product: " + pq.getProduct().getName() + ", Quantity: " + pq.getQuantity());
                        }
                    } else if (custChoice == 5) {
                        System.out.println("Products:");
                        for (Product p : productService.getAllProducts())
                            System.out.println(p);
                    } else if (custChoice == 6) {
                        System.out.println("Exiting Customer Menu...");
                        break;
                    }
                }
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            }
        }
        sc.close();
    }
}

