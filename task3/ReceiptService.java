package ua.university.task3;

import ua.university.task1.Order;

import java.io.IOException;

public class ReceiptService{
    public void generate(Order order){
        try (ReceiptWriter writer = new ReceiptWriter()){
            String content = "Receipt for order: " + order.id();
            writer.write(content);
        } catch (IOException e) {
            throw new ReceiptGenerationException("Error writing Receipt for order: " + order.id(), e);
        }
    }
}
