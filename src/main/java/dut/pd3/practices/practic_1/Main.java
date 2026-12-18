package dut.pd3.practices.practic_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

        // Створення категорій
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        // Каталог товарів
        List<Product> catalog = List.of(
                new Product(1, "Ноутбук", 19999.99, "Високопродуктивний ноутбук для роботи та ігор", electronics),
                new Product(2, "Смартфон", 12999.50, "Смартфон з великим екраном та високою автономністю", smartphones),
                new Product(3, "Навушники", 2499.00, "Бездротові навушники з шумозаглушенням", accessories)
        );

        Cart cart = new Cart();
        List<Order> orderHistory = new ArrayList<>();

        while (true) {
            System.out.println("\n=== ІНТЕРНЕТ-МАГАЗИН ===");
            System.out.println("1 - Переглянути список товарів");
            System.out.println("2 - Додати товар до кошика");
            System.out.println("3 - Видалити товар з кошика");
            System.out.println("4 - Переглянути кошик");
            System.out.println("5 - Зробити замовлення");
            System.out.println("6 - Історія замовлень");
            System.out.println("7 - Пошук товару за назвою або категорією");
            System.out.println("0 - Вийти");
            System.out.print("Ваш вибір: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Будь ласка, введіть число!");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // очищення буфера

            switch (choice) {
                case 1 -> catalog.forEach(System.out::println);

                case 2 -> {
                    System.out.print("Введіть ID товару для додавання: ");
                    int addId = scanner.nextInt();
                    Product found = catalog.stream()
                            .filter(p -> p.getId() == addId)
                            .findFirst()
                            .orElse(null);

                    if (found != null) {
                        cart.addProduct(found);
                        System.out.println("Товар додано до кошика: " + found.getName());
                    } else {
                        System.out.println("Товар з таким ID не знайдено.");
                    }
                }

                case 3 -> {
                    System.out.print("Введіть ID товару для видалення з кошика: ");
                    int removeId = scanner.nextInt();
                    if (cart.removeProductById(removeId)) {
                        System.out.println("Товар видалено з кошика.");
                    } else {
                        System.out.println("Товару з таким ID немає у кошику.");
                    }
                }

                case 4 -> System.out.println(cart);

                case 5 -> {
                    if (cart.getProducts().isEmpty()) {
                        System.out.println("Кошик порожній. Додайте товари перед оформленням замовлення.");
                    } else {
                        Order order = new Order(cart);
                        orderHistory.add(order);
                        System.out.println("Замовлення оформлено!");
                        System.out.println(order);
                        cart.clear();
                    }
                }

                case 6 -> {
                    if (orderHistory.isEmpty()) {
                        System.out.println("Історія замовлень порожня.");
                    } else {
                        System.out.println("\n--- ІСТОРІЯ ЗАМОВЛЕНЬ ---");
                        for (int i = 0; i < orderHistory.size(); i++) {
                            System.out.println("Замовлення #" + (i + 1));
                            System.out.println(orderHistory.get(i));
                            System.out.println("-------------------------");
                        }
                    }
                }

                case 7 -> {
                    System.out.print("Введіть ключове слово (назва або категорія): ");
                    String query = scanner.nextLine().toLowerCase();
                    List<Product> results = catalog.stream()
                            .filter(p -> p.getName().toLowerCase().contains(query) ||
                                         p.getCategory().getName().toLowerCase().contains(query))
                            .toList();

                    if (results.isEmpty()) {
                        System.out.println("Нічого не знайдено.");
                    } else {
                        results.forEach(System.out::println);
                    }
                }

                case 0 -> {
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    return;
                }

                default -> System.out.println("Невідома опція. Спробуйте ще раз.");
            }
        }
    }

}
}