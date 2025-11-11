package FIG4;

import java.time.LocalDate;

public class GroundShipping implements Shipping {

    @Override
    public double getCost(Order order) {
        if (order.getTotal() > 100) {
            return 0;
        }
        return Math.max(10, order.getTotalWeight() * 1.5);
    }

    @Override
    public String getDate(Order order) {
        return LocalDate.now().plusDays(5).toString();
    }
}
