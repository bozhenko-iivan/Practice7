package ua.university;

import ua.university.task1.Order;
import ua.university.task2.OrderProcessingException;
import ua.university.task2.OrderService;
import ua.university.task3.ReceiptGenerationException;
import ua.university.task3.ReceiptService;

public class Main {
    static void main() {
        System.out.println("---------Task 1----------");

        try {
            Order validOrder = new Order(12345678, "abob@gmail.com", 200);
            System.out.println(validOrder);
        } catch (IllegalArgumentException e) {
            System.err.println("Error occurred: " + e.getMessage());
        }
        System.out.println("Invalid order");
        try {
            Order invalidOrder = new Order(-213, "abob@gmail.com", 110);
            System.out.println(invalidOrder);
        } catch (IllegalArgumentException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }

        System.out.println("---------Task 2----------");

        Order order1 = new Order(43513642, "bobabop@gmail.com", 12221);
        OrderService orderService = new OrderService();
        try {
            orderService.checkout(order1);
        } catch (OrderProcessingException e) {
            System.err.println("Error occurred: " + e.getCause().getMessage());
        }

        System.out.println("---------Task 3----------");
        Order order = new Order(92134134, "biba@gmail.com", 1111);
        ReceiptService receiptService = new ReceiptService();
        System.out.println("Generating Receipt for order: " + order.id());
        try {
            receiptService.generate(order);
        } catch (ReceiptGenerationException e) {
            System.err.println("Error occurred: " + e.getCause().getMessage());
        }

        System.out.println("---------Task 4----------");

    }
}
