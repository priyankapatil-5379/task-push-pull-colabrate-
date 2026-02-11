package loop;

class Order {
    int orderId;
    String orderType;
    double orderAmount;

    Order(int orderId, String orderType, double orderAmount) {
        this.orderId = orderId;
        this.orderType = orderType;
        this.orderAmount = orderAmount;
    }

    void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Type: " + orderType);
        System.out.println("Order Amount: " + orderAmount);
    }

    public static void main(String[] args) {

        Order order1 = new Order(101, "Online", 7500);
        Order order2 = new Order(102, "Online", 8500);

        for (int i = 1; i <= 5; i++) {
            double amount = i * 2000;

            if (amount == 0) {
                continue;
            }

            if (amount > 10000) {
                break;
              } 

            System.out.println("Processing Order Amount: " + amount);

            if (amount > 0) {
                System.out.println("Valid Order");
            } else {
                System.out.println("Invalid Order");
            }

            if (amount > 0) {
                if (amount <= 3000) {
                    System.out.println("Small Order");
                } else if (amount <= 7000) {
                    System.out.println("Medium Order");
                } else {
                    System.out.println("Large Order");
                }
            }

            int status = i;

            switch (status) {
                case 1:
                    System.out.println("Order Status: New");
                    break;
                
                case 2:
                    System.out.println("Order Status: Processing");
                    break;
                
                case 3:
                    System.out.println("Order Status: Completed");
                    break;
                default:
                    System.out.println("Unknown Status");
            }
        }

        System.out.println("--- Final Order Details ---");
        order1.displayOrder();
        order2.displayOrder();
        return;
    }
}
