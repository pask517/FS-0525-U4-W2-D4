package andreapascarella.exercises.exercise1;

import andreapascarella.Customer;
import andreapascarella.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        Customer andrea = new Customer("Andrea", 2);
        Customer roberto = new Customer("Roberto", 2);
        Customer filippo = new Customer("Filippo", 2);
        Customer piero = new Customer("Piero", 2);
        Customer gianni = new Customer("Gianni", 2);
        Customer franco = new Customer("Franco", 2);
        Customer giuseppe = new Customer("Giuseppe", 2);
        Customer carlo = new Customer("Carlo", 2);

        Order order1 = new Order(andrea);
        Order order2 = new Order(roberto);
        Order order3 = new Order(filippo);
        Order order4 = new Order(andrea);
        Order order5 = new Order(franco);
        Order order6 = new Order(andrea);
        Order order7 = new Order(filippo);
        Order order8 = new Order(roberto);

        ArrayList<Order> orders = new ArrayList<>();
        orders.add(order1);
        orders.add(order2);
        orders.add(order3);
        orders.add(order4);
        orders.add(order5);
        orders.add(order6);
        orders.add(order7);
        orders.add(order8);

        Map<Customer, List<Order>> ordersByCustomer = orders.stream().collect(Collectors.groupingBy(Order::getCustomer));
        ordersByCustomer.forEach((customer, ordersList) -> System.out.println("Lista ordini di " + customer.getName() + ": " + ordersList));
    }
}
