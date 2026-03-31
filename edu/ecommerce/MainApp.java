package edu.ecommerce;

public class MainApp {
    public static void main(String[] args) {
        Order order = new Order("ORD-001", "Budi Santoso");

        Order.OrderItem[] items = {
                order.new OrderItem("Laptop", 12000000, 1),
                order.new OrderItem("Mouse Wireless", 250000, 2),
                order.new OrderItem("Keyboard Mechanical", 800000, 1)
        };

        order.hitungTotal(items);
        order.tampilkanRincian(items);
    }
}