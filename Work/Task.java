import java.util.ArrayList;
import java.util.List;

public class Task {

    public static class Order {
        public String productName;
        public int quantity;
        public double price;
    }

    public interface IPayment {
        void processPayment(double amount);
    }

    public interface IDelivery {
        void deliverOrder(Order order);
    }

    public interface INotification {
        void sendNotification(String message);
    }

    public interface IDiscount {
        double apply(double total);
    }

    public static class CreditCardPayment implements IPayment {
        public void processPayment(double amount) {
            System.out.println(amount);
        }
    }

    public static class PayPalPayment implements IPayment {
        public void processPayment(double amount) {
            System.out.println(amount);
        }
    }

    public static class CourierDelivery implements IDelivery {
        public void deliverOrder(Order order) {
            System.out.println(order.productName);
        }
    }

    public static class SmsNotification implements INotification {
        public void sendNotification(String message) {
            System.out.println(message);
        }
    }

    public static class HolidayDiscount implements IDiscount {
        public double apply(double total) {
            return total * 0.85;
        }
    }

    public static class DiscountCalculator {
        public double calculate(Order order, IDiscount discount) {
            double basePrice = order.price * order.quantity;
            return discount.apply(basePrice);
        }
    }

    public static class OrderManager {
        public IPayment paymentProcessor;
        public IDelivery deliveryService;
        public INotification notificationService;

        public void process(Order order, double finalAmount) {
            paymentProcessor.processPayment(finalAmount);
            deliveryService.deliverOrder(order);
            notificationService.sendNotification(order.productName);
        }
    }
}