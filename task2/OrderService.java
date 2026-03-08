package ua.university.task2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.university.task1.Order;

public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    public void checkout(Order order) {
        try {
            callPayment(order);
            log.info("Success for id: " , order.id());
        } catch (PaymentGatewayException e) {
            String errorMsg = ("Payment failed for ID: " + order.id() + " for email: " + order.userEmail());
            log.error(errorMsg, e);
            throw new OrderProcessingException(errorMsg, e);
        }
    }

    private void callPayment(Order order) throws PaymentGatewayException {
        throw new PaymentGatewayException("Error 404 while payment for order: " + order.id() + " time limit exceeded");
    }
}
