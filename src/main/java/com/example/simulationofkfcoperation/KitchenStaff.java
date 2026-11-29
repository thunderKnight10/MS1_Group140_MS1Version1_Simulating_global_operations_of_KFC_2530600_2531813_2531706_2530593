package com.example.simulationofkfcoperation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class KitchenStaff extends User {

    private String kitchenStation;
    private String shiftTime;

    public KitchenStaff() {
    }

    public KitchenStaff(int userId, String username, String password, String name, String email, String phone,
                        String kitchenStation, String shiftTime) {
        super(userId, username, password, name, email, phone);
        this.kitchenStation = kitchenStation;
        this.shiftTime = shiftTime;
    }


    public List<Order> getActiveOrders() {
        List<Order> result = new ArrayList<>();
        List<Order> allOrders = OrderFileManager.loadOrders();

        for (Order o : allOrders) {
            if (!o.getStatus().equalsIgnoreCase("Completed")) {
                result.add(o);
            }
        }
        return result;
    }


    public List<Order> getTodaysOrders() {
        List<Order> todayOrders = new ArrayList<>();
        String today = LocalDate.now().toString();
        List<Order> allOrders = OrderFileManager.loadOrders();

        for (Order o : allOrders) {
            if (o.getOrderDate().equals(today)) {
                todayOrders.add(o);
            }
        }
        return todayOrders;
    }


    public Order findOrder(String orderId) {
        List<Order> allOrders = OrderFileManager.loadOrders();

        for (Order o : allOrders) {
            if (o.getOrderId().equalsIgnoreCase(orderId)) {
                return o;
            }
        }
        return null;
    }


    public boolean changeOrderStatus(String orderId, String currentStatus, String newStatus) {
        List<Order> allOrders = OrderFileManager.loadOrders();

        for (Order o : allOrders) {
            if (o.getOrderId().equalsIgnoreCase(orderId) && o.getStatus().equalsIgnoreCase(currentStatus)) {
                o.setStatus(newStatus);
                OrderFileManager.saveOrders(allOrders);
                return true;
            }
        }
        return false;
    }

    public String getKitchenStation() {
        return kitchenStation;
    }

    public void setKitchenStation(String kitchenStation) {
        this.kitchenStation = kitchenStation;
    }

    public String getShiftTime() {
        return shiftTime;
    }

    public void setShiftTime(String shiftTime) {
        this.shiftTime = shiftTime;
    }

    @Override
    public String toString() {
        return "KitchenStaff: " + getName() + " | Station: " + kitchenStation + " | Shift: " + shiftTime;
    }
}
