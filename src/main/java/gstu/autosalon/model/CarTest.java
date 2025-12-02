package gstu.autosalon.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarTest {

    @Test
    public void testCarCreation() {
        Car car = new Car(1, "Toyota", "Camry", 2022,  25000.0);

        assertEquals(1, car.getId());
        assertEquals("Toyota", car.getBrand());
        assertEquals("Camry", car.getModel());
        assertEquals(2022, car.getYear());
        // assertEquals("Black", car.getColor());
        assertEquals(25000.0, car.getPrice(), 0.01);
        //assertTrue(car.isAvailable());
    }

    @Test
    public void testCarToString() {
        Car car = new Car(1, "Toyota", "Camry", 2022,25000.0);
        String expected = "Toyota Camry 2022 (Black) - 25000.00 руб. [В наличии]";
        assertEquals(expected, car.toString());
    }
}