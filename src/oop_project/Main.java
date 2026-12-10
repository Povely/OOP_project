package oop_project;

import java.util.ArrayList;


public class Main {
    static address d=new address();
     static cart Cart = new cart();
    static Bill_Summary billpage = new Bill_Summary();
    static promo promopage = new promo();
    static Delivery_Time_and_Notes tn =new Delivery_Time_and_Notes();
    

    // بيانات الأوردر
    public static ArrayList<String> items = new ArrayList<>();
    public static ArrayList<Integer> quantities = new ArrayList<>();
    public static ArrayList<String> details = new ArrayList<>();
    public static ArrayList<Double> prices = new ArrayList<>();
    public static ArrayList<Double> totals = new ArrayList<>();

    // بيانات الخصم والبرومو
    public static String promoCode = "";
    public static Double discountRate = 0.0;

    // بيانات العنوان
    public static String deliveryAddress = "No address selected";
    public static String deliveryPhone = "";

    // بيانات التوصيل والملاحظات
    public static String deliveryTime = "ASAP";
    public static String Notes = "None";

    // بيانات الحساب والدفع والريسيت
    public static Double subtotal = 0.0;
    public static Double discountAmount = 0.0;
    public static Double deliveryFee = 2.0;
    public static Double grandTotal = 0.0;

    public static String paymentMethod = "Cash on Delivery";
    public static String lastOrderId = "#1001";
    public static String lastReceiptText = "";

    public static void main(String[] args) {
        if (combo.Combo == null) {
            combo.Combo = new combo();
        }
        combo.Combo.setVisible(true);

        addOrder("Item 1", 1, "Details 1", 10.0);
        addOrder("Item 2", 2, "Details 2", 5.0);
    }

    static void addOrder(String item, int qty, String detail, double price) {
        double total = price * qty;
        items.add(item);
        quantities.add(qty);
        details.add(detail);
        prices.add(price);
        totals.add(total);

        calculateTotals();

        if (Cart != null) {
            Cart.refreshCart();
        }
    }

    public static void calculateTotals() {
        double sum = 0.0;
        for (int i = 0; i < items.size(); i++) {
            double lineTotal = prices.get(i) * quantities.get(i);
            sum += lineTotal;
        }
        subtotal = sum;
        discountAmount = subtotal * discountRate;
        if (subtotal > 0.0) {
            grandTotal = subtotal - discountAmount + deliveryFee;
        } else {
            grandTotal = 0.0;
        }
    }

    
}