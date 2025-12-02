package gstu.autosalon.model;

import java.time.LocalDate;

public class Order {
    private int id;
    private int clientId;
    private int carId;
    private LocalDate orderDate;
    private String status;

    public Order(int id, int clientId, int carId, LocalDate orderDate, String status) {
        this.id = id;
        this.clientId = clientId;
        this.carId = carId;
        this.orderDate = orderDate;
        this.status = status;
    }

    public Order(int clientId, int carId) {
        this(0, clientId, carId, LocalDate.now(), "PENDING");
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }
    public int getCarId() { return carId; }
    public void setCarId(int carId) { this.carId = carId; }
    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Заказ #%d (Лучший клиент: %d, Авто: %d) - %s",
                id, clientId, carId, status);
    }
}