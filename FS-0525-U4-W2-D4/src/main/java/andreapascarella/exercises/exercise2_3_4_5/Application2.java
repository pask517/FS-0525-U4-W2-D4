package andreapascarella.exercises.exercise2_3_4_5;

import andreapascarella.Customer;
import andreapascarella.Order;
import andreapascarella.Product;
import com.github.javafaker.Faker;

import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Application2 {
    public static void main(String[] args) {

        Supplier<ArrayList<Product>> randomProductsListSupplier = () -> {
            ArrayList<Product> randomProducts = new ArrayList<>();
            Faker faker = new Faker(Locale.ITALIAN);
            Random rndm = new Random();
            for (int i = 0; i < 30; i++) {
                randomProducts.add(new Product(faker.dragonBall().character(), faker.food().ingredient(), rndm.nextInt(0, 100)));
            }
            return randomProducts;
        };
        ArrayList<Product> products = randomProductsListSupplier.get();
        products.forEach(System.out::println);

        Supplier<ArrayList<Customer>> randomCustomersListSupplier = () -> {
            ArrayList<Customer> randomCustomers = new ArrayList<>();
            Faker faker = new Faker(Locale.ITALIAN);
            Random rndm = new Random();
            for (int i = 0; i < 10; i++) {
                randomCustomers.add(new Customer(faker.harryPotter().character(), rndm.nextInt(1, 5)));
            }
            return randomCustomers;
        };

        ArrayList<Customer> customers = randomCustomersListSupplier.get();
        customers.forEach(System.out::println);


        Supplier<ArrayList<Order>> randomOrdersListSupplier = () -> {
            ArrayList<Order> randomOrders = new ArrayList<>();
            Random rndm = new Random();
            for (int i = 0; i < 30; i++) {
                randomOrders.add(new Order(customers.get(rndm.nextInt(0, 9))));
            }
            randomOrders.forEach(order -> order.addProduct(products.get(rndm.nextInt(0, 29))));
            return randomOrders;
        };

        ArrayList<Order> orders = randomOrdersListSupplier.get();
        orders.forEach(order -> System.out.println("Ordine creato da " + order.getCustomer().getName() + " che ordinato: " + order.getProducts()));

//--------------------------------------------------------------------------ESERCIZIO 2---------------------------------------------------------------------

        Map<Customer, Double> ordersValuePerCustomer = orders.stream().collect(Collectors.groupingBy(Order::getCustomer, Collectors.summingDouble(Order::getTotal)));
        ordersValuePerCustomer.forEach((customer, orderValue) -> System.out.println("Il totale degli ordini di " + customer.getName() + " ammonta a " + orderValue));

//--------------------------------------------------------------------------ESERCIZIO 3---------------------------------------------------------------------

        List<Product> top10MostExpensiveProducts = products.stream().sorted(Comparator.comparing(Product::getPrice).reversed()).limit(10).toList();
        System.out.println("I 10 prodotti piú costosi sono: " + top10MostExpensiveProducts);

//--------------------------------------------------------------------------ESERCIZIO 4---------------------------------------------------------------------

        double averageValuesOfOrders = orders.stream().collect(Collectors.averagingDouble(Order::getTotal));
        System.out.println("La media degli importi degli ordini é: " + averageValuesOfOrders);

//--------------------------------------------------------------------------ESERCIZIO 5---------------------------------------------------------------------

        Map<String, Double> productsPerCategory = products.stream().collect(Collectors.groupingBy(Product::getCategory, Collectors.summingDouble(Product::getPrice)));
        productsPerCategory.forEach((category, total) -> System.out.println("La somma dei prodotti nella cateogoria " + category + " é: " + total));
    }
}
