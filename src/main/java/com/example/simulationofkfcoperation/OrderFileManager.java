package com.example.simulationofkfcoperation;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderFileManager {
    private static final String FILE_NAME = "orders.txt";

    public static List<Order> loadOrders() {
        List<Order> orders = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            String today = LocalDate.now().toString();
            orders.add(new Order("ORD-1", today, "12:00", "Pending", "Zinger Burger, Fries", 2, 0.0));
            orders.add(new Order("ORD-2", today, "12:10", "Preparing", "Hot & Crispy Chicken", 1, 0.0));
            orders.add(new Order("ORD-3", today, "12:20", "Ready", "Twister Wrap, Pepsi", 3, 0.0));
            saveOrders(orders);
            return orders;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                orders.add(new Order(p[0], p[1], p[2], p[3], p[4], Integer.parseInt(p[5]), 0.0));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return orders;
    }

    public static void saveOrders(List<Order> orders) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Order o : orders) {
                pw.println(o.getOrderId() + "|" + o.getOrderDate() + "|" + o.getOrderTime()
                        + "|" + o.getStatus() + "|" + o.getFoodItems() + "|" + o.getQuantity());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
