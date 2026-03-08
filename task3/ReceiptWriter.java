package ua.university.task3;

import java.io.IOException;

public class ReceiptWriter implements AutoCloseable {
    public ReceiptWriter() {
        System.out.println("ReceiptWriter is open");
    }

    public void write(String message) throws IOException {
        System.out.println("Writing Receipt: " + message);
        throw new IOException("Disk is damaged!");
    }

    @Override
    public void close() throws IOException {
        System.out.println("Closing ReceiptWriter");
    }
}
