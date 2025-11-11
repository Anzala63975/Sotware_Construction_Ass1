package FIG4;

public class Main {
    public static void main(String[] args) {
        Product laptop = new Product("Laptop", 2.5, 1200);
        Product mouse = new Product("Mouse", 0.2, 25);
        Product keyboard = new Product("Keyboard", 0.8, 45);

        Order groundOrder = new Order();
        groundOrder.addLineItem(new LineItem(laptop, 1));
        groundOrder.addLineItem(new LineItem(mouse, 2));
        groundOrder.addLineItem(new LineItem(keyboard, 1));
        groundOrder.setShippingType(new GroundShipping());

        System.out.println("======== GROUND SHIPPING ORDER ========");
        for (int i = 0; i < groundOrder.getLineItems().size(); i++) {
            LineItem li = groundOrder.getLineItems().get(i);
            System.out.println("→ " + li.getQuantity() + " × " + li.getProduct().getName()
                    + " | Unit Price: $" + li.getProduct().getPrice()
                    + " | Total: $" + li.getTotalPrice());
        }

        System.out.println("---------------------------------");
        System.out.println("Total Items: " + groundOrder.getLineItems().size());
        System.out.println("Total Weight: " + groundOrder.getTotalWeight() + " kg");
        System.out.println("Order Total Price: $" + groundOrder.getTotal());
        System.out.println("Shipping Cost: $" + groundOrder.getShippingCost());
        System.out.println("Delivery Date: " + groundOrder.getShippingDate());
        System.out.println("=================================\n");

        Order airOrder = new Order();
        airOrder.addLineItem(new LineItem(laptop, 1));
        airOrder.addLineItem(new LineItem(mouse, 1));
        airOrder.setShippingType(new AirShipping());

        System.out.println("======== AIR SHIPPING ORDER ========");
        for (int i = 0; i < airOrder.getLineItems().size(); i++) {
            LineItem li = airOrder.getLineItems().get(i);
            System.out.println("→ " + li.getQuantity() + " × " + li.getProduct().getName()
                    + " | Unit Price: $" + li.getProduct().getPrice()
                    + " | Total: $" + li.getTotalPrice());
        }

        System.out.println("---------------------------------");
        System.out.println("Total Items: " + airOrder.getLineItems().size());
        System.out.println("Total Weight: " + airOrder.getTotalWeight() + " kg");
        System.out.println("Order Total Price: $" + airOrder.getTotal());
        System.out.println("Shipping Cost: $" + airOrder.getShippingCost());
        System.out.println("Delivery Date: " + airOrder.getShippingDate());
        System.out.println("=================================");
    }
}
