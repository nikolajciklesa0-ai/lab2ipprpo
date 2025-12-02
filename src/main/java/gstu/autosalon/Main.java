package gstu.autosalon;

import gstu.autosalon.model.Car;
import gstu.autosalon.model.Client;
import gstu.autosalon.model.Order;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== АВТОСАЛОН ===");

        // Создаем автомобили
        List<Car> cars = new ArrayList<>();
        cars.add(new Car(1, "Audi", "A8", 2006, 25000.0));
        cars.add(new Car(2, "BMW", "X5", 20005, 50000.0));

        // Создаем клиентов
        List<Client> clients = new ArrayList<>();
        clients.add(new Client("Иван", "Петров", "ivan@mail.com", "+375291234567", 30000.0));
        clients.add(new Client("Мария", "Сидорова", "maria@mail.com", "+375297654321", 45000.0));

        // Выводим информацию
        System.out.println("\n=== АВТОМОБИЛИ ===");
        for (Car car : cars) {
            System.out.println(car);
        }

        System.out.println("\n=== КЛИЕНТЫ ===");
        for (Client client : clients) {
            System.out.println(client);
        }

        // Создаем заказ
        Order order = new Order(1, 1);
        System.out.println("\n=== ЗАКАЗ ===");
        System.out.println(order);
    }
}