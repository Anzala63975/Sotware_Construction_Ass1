package FIG4;

import java.time.LocalDate;

public class AirShipping implements Shipping {
    public double getCost(Order order) {
        return order.getTotalWeight() * 3.0;
    }

    public String getDate(Order order) {
        return LocalDate.now().plusDays(2).toString();
    }
}
