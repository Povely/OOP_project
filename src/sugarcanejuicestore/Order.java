package sugarcanejuicestore;

import static sugarcanejuicestore.Main.activeDiscountPercent;
import static sugarcanejuicestore.Main.allOrders;
import static sugarcanejuicestore.Main.clearSessionCart;
import static sugarcanejuicestore.Main.currentCart;
import static sugarcanejuicestore.Main.currentUser;
import static sugarcanejuicestore.Main.pendingDeliveryAddress;
import static sugarcanejuicestore.Main.pendingPaymentMethod;
import static sugarcanejuicestore.Main.random;
import static sugarcanejuicestore.Main.selectedOrder;

public class Order {
    private int orderId;
    private String customerUsername;
    private String itemsDetails;
    private String deliveryAddress;
    private String paymentMethod;
    private double subtotal;
    private double discountPercent;
    private double totalPrice;
    private String status;


    public Order() {
        this.status = "Pending";
    }

    public Order(int orderId, String customerUsername, String itemsDetails, String deliveryAddress,
                 String paymentMethod, double subtotal, double discountPercent) {
        this.orderId = orderId;
        this.customerUsername = customerUsername;
        this.itemsDetails = itemsDetails;
        this.deliveryAddress = deliveryAddress;
        this.paymentMethod = paymentMethod;
        this.subtotal = subtotal;
        this.discountPercent = discountPercent;
        this.totalPrice = applyDiscount(discountPercent);
            this.status = "Pending";
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public String getItemsDetails() {
        return itemsDetails;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public double getTotalPrice() {
        return totalPrice+Main.deliveryfees;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double applyDiscount(double percent) {
        double discountAmt = subtotal * (percent / 100.0);
        return subtotal - discountAmt;
    }

    public double calculatePrice() {
        return totalPrice + Main.deliveryfees;
    }

    public String getSummary() {
        return "Order #" + orderId + " | Customer: " + customerUsername + " | Total: " + totalPrice + " EGP | Status: " + status;
    }

    @Override
    public String toString() {
        return getSummary();
    }
    
    public static Order findOrderById(int orderId) {
        for (int i = 0; i < allOrders.size(); i++) {
            if (allOrders.get(i).getOrderId() == orderId) {
                return allOrders.get(i);
            }
        }
        return null;
    }
    public static Order placeCurrentOrder() {
        int randomId = 1000 + random.nextInt(9000);
        while (Order.findOrderById(randomId) != null) {
            randomId = 1000 + random.nextInt(9000);
        }

        String details = "";
        for (int i = 0; i < currentCart.size(); i++) {
            details = details + currentCart.get(i).getSummary();
            if (i < currentCart.size() - 1) {
                details = details + "\n";
            }
        }

        String custName = (currentUser != null) ? currentUser.getUsername() : "guest";
        String addr = pendingDeliveryAddress;
        if (addr.trim().equals("") && currentUser instanceof Customer) {
            addr = ((Customer) currentUser).getAddress();
        }

        Order newOrder = new Order(
                randomId,
                custName,
                details,
                addr,
                pendingPaymentMethod,
                CartItem.getCartSubtotal(),
                activeDiscountPercent
                        );
        allOrders.add(newOrder);

        if (currentUser instanceof Customer) {
            ((Customer) currentUser).incrementOrdersCount();
        }

        selectedOrder = newOrder;
        clearSessionCart();
        return newOrder;
    }
}
