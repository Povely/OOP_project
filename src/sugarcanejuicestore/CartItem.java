package sugarcanejuicestore;

import static sugarcanejuicestore.Main.activeDiscountPercent;
import static sugarcanejuicestore.Main.currentCart;

public class CartItem {
    private Product product;
    private String size;
    private String addons;
    private int sugarPercent;
    private int quantity;
    private double unitPrice;


    public CartItem() {
        this.size = "Small";
        this.addons = "None";
        this.sugarPercent = 50;
        this.quantity = 1;
        this.unitPrice = 0.0;
    }

    public CartItem(Product product, String size, String addons, int sugarPercent, int quantity, double unitPrice) {
        this.product = product;
        this.size = size;
        this.addons = addons;
        this.sugarPercent = sugarPercent;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getAddons() {
        return addons;
    }

    public void setAddons(String addons) {
        this.addons = addons;
    }

    public int getSugarPercent() {
        return sugarPercent;
    }

    public void setSugarPercent(int sugarPercent) {
        this.sugarPercent = sugarPercent;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double calculatePrice() {
        return unitPrice * quantity;
    }

    public String getSummary() {
        return quantity + " x " + product.getName() + " ( " + size + ", Sugar " + sugarPercent + "%, Addons: " + addons + " ) = " + calculatePrice() + " EGP";
    }

 
 public static double getCartSubtotal() {
        double sum = 0.0;
        for (int i = 0; i < currentCart.size(); i++) {
            sum = sum + currentCart.get(i).calculatePrice();
        }
        return sum;
    }

    public static double getCartDiscountAmount() {
        return getCartSubtotal() * (activeDiscountPercent / 100.0);
    }

    public static double getCartFinalTotal() {
          return getCartSubtotal() - getCartDiscountAmount() ;
    }
    
}
