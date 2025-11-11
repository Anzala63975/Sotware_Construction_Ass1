package FIG4;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<LineItem> lineItems = new ArrayList<>();
    private Shipping shipping;

    public void addLineItem(LineItem item) {
        lineItems.add(item);
    }

    // Total price (simple for loop)
    public double getTotal() {
        double total = 0;
        for (LineItem item : lineItems) {
            total += item.getTotalPrice();
        }
        return total;
    }

    // Total weight (simple for loop)
    public double getTotalWeight() {
        double weight = 0;
        for (LineItem item : lineItems) {
            weight += item.getTotalWeight();
        }
        return weight;
    }

    // Set shipping type
    public void setShippingType(Shipping shipping) {
        this.shipping = shipping;
    }

    // Get shipping cost
    public double getShippingCost() {
        if (shipping == null) {
            throw new IllegalStateException("Shipping type not set!");
        }
        return shipping.getCost(this);
    }

    // Get delivery date
    public String getShippingDate() {
        if (shipping == null) {
            throw new IllegalStateException("Shipping type not set!");
        }
        return shipping.getDate(this);
    }

    // Get list of all line items
    public List<LineItem> getLineItems() {
        return lineItems;
    }

    // Get names of all products
    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        for (LineItem item : lineItems) {
            names.add(item.getProduct().getName());
        }
        return names;
    }

    // Get first product name
    public String getFirstProductName() {
        if (lineItems.isEmpty()) {
            return null;
        } else {
            return lineItems.get(0).getProduct().getName();
        }
    }

    @Override
    public String toString() {
        return "Order has " + lineItems.size() + " items, total $" + getTotal()
                + ", total weight " + getTotalWeight() + "kg";
    }
}
