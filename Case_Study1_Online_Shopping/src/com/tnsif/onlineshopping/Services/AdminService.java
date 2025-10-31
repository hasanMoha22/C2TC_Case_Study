package com.tnsif.onlineshopping.Services;


import java.util.ArrayList;
import java.util.List;
import com.tnsif.onlineshopping.entities.Admin;

public class AdminService {
    private List<Admin> admins = new ArrayList<>();

    public void addAdmin(Admin admin) {
        admins.add(admin);
        System.out.println("Admin created successfully!");
    }

    public List<Admin> getAdmins() { return admins; }
}

