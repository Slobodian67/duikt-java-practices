package dut.pd3.practices.practic_4;

import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Faker faker = new Faker();
        List<Product> orders = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            orders.add(Electronics.builder()
                    .name(faker.commerce().productName())
                    .price(Double.parseDouble(faker.commerce().price().replace(",", ".")))
                    .warrantyMonths(faker.number().numberBetween(6, 36))
                    .build());

            orders.add(Clothing.builder()
                    .name(faker.commerce().productName())
                    .price(Double.parseDouble(faker.commerce().price().replace(",", ".")))
                    .size(faker.options().option("S", "M", "L", "XL"))
                    .build());
        }

        OrderProcessor<Product> processor = new OrderProcessor<>();
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // Обробка через лямбда-вираз та посилання на метод
        orders.forEach(order -> executor.submit(() -> processor.processOrder(order)));

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("\nФільтрація лише одягу (метод-референс):");
        orders.stream()
                .filter(p -> p instanceof Clothing)
                .forEach(System.out::println);
    }
}
