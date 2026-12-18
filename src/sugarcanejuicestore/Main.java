package sugarcanejuicestore;

import java.util.ArrayList;
import java.util.Random;
import javax.swing.SwingUtilities;

public final class Main {

   public static final String CURRENCY = "EGP";
    public static final double MEDIUM_EXTRA = 5.0;
    public static final double LARGE_EXTRA = 10.0;

    public static ArrayList<User> users = new ArrayList<User>();
    public static ArrayList<Product> menuProducts = new ArrayList<Product>();
    public static ArrayList<CartItem> currentCart = new ArrayList<CartItem>();
    public static ArrayList<Order> allOrders = new ArrayList<Order>();
    public static ArrayList<PromoCode> promoCodes = new ArrayList<PromoCode>();
    public static ArrayList<FeedbackItem> feedbacks = new ArrayList<FeedbackItem>();

    public static User currentUser = null;
    public static Product selectedProduct = null;
    public static Order selectedOrder = null;
    public static double activeDiscountPercent = 0.0;
    public static String activePromoCode = "";
    public static String pendingDeliveryAddress = "";
    public static String pendingPaymentMethod = "Cash on Delivery";
    public static double deliveryfees = 20.0;
    public static int nextProductId = 1;
    public static Random random = new Random();
    private static boolean initialized = false;


    public static void clearSessionCart() {
        currentCart.clear();
        activeDiscountPercent = 0.0;
        activePromoCode = "";
    }

    

    public static double getTotalRevenue() {
        double total = 0.0;
        for (int i = 0; i < allOrders.size(); i++) {
            total = total + allOrders.get(i).getTotalPrice();
        }
        return total;
    }

    public static int getCustomersCount() {
        int count = 0;
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i) instanceof Customer) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        initSampleData();
        SwingUtilities.invokeLater(() -> {
            new WelcomeFrame().setVisible(true);
        });
    }

    static void initSampleData() {
        if (initialized) {
            return;
        }
        initialized = true;

        users.add(new Admin("admin", "1234", "01000000000"));
        users.add(new Customer("popa", "0000", "010", "Cairo, Nasr City, Building 12"));

        Customer c2 = new Customer("sara", "1234", "01122334455", "Giza, Dokki, Street 5");
        c2.setOrdersCount(1);
        users.add(c2);

        menuProducts.add(new Product(nextProductId++, "Pure Sugarcane Juice", 15.0,
                "Freshly pressed natural green sugarcane juice served chilled.",  "pure_sugarcane.jpg"));
        menuProducts.add(new Product(nextProductId++, "Sugarcane Extra Frost", 18.0,
                "Double-chilled sugarcane juice with crushed ice foam.", "extra_frost.jpg"));
        menuProducts.add(new Product(nextProductId++, "Sugarcane with Ginger", 22.0,
                "Fresh sugarcane blended with natural spicy ginger root.",  "ginger_cane.jpg"));
        menuProducts.add(new Product(nextProductId++, "Sugarcane with Milk", 25.0,
                "Traditional Egyptian Qasab bel Laban, creamy and refreshing.", "milk_cane.jpg"));
        menuProducts.add(new Product(nextProductId++, "Sugarcane with Mint", 20.0,
                "Pressed sugarcane infused with fresh garden mint leaves.",  "mint_cane.jpg"));
        menuProducts.add(new Product(nextProductId++, "Sugarcane with Lemon", 20.0,
                "Sweet sugarcane balanced with fresh squeezed lemon.",  "lemon_cane.jpg"));
        menuProducts.add(new Product(nextProductId++, "Sugarcane with Mango", 30.0,
                "Rich tropical mix of fresh mango puree and sugarcane.", "mango_cane.jpg"));
        menuProducts.add(new Product(nextProductId++, "Sugarcane with Banana", 28.0,
                "Smooth energy blend of banana and fresh sugarcane.", "banana_cane.jpg"));
  menuProducts.add(new Product(nextProductId++, "Sugarcane 1L Bottle", 50.0,
                "Sealed 1 Liter fresh sugarcane bottle for home or gatherings.", "bottle_1l.jpg"));
        menuProducts.add(new Product(nextProductId++, "Sugarcane 2L Family Bottle", 90.0,
                "Sealed 2 Liter family pack pressed right before delivery.", "bottle_2l.jpg"));
               promoCodes.add(new PromoCode("QASAB10", 10.0, true));
        promoCodes.add(new PromoCode("FRESH20", 20.0, true));
        promoCodes.add(new PromoCode("VIP15", 15.0, false));

        Order o1 = new Order(1042, "ali", "2x Pure Sugarcane Juice (Large, Sugar 75%) = 50.0 EGP",
                "Cairo, Nasr City, Building 12", "Cash on Delivery", 50.0, 0.0);
        o1.setStatus("Delivered");
        allOrders.add(o1);

        Order o2 = new Order(2315, "sara", "1x Sugarcane with Milk (Medium, Sugar 50%) = 30.0 EGP",
                "Giza, Dokki, Street 5", "Mobile Wallet", 30.0, 10.0);
        o2.setStatus("Pending");
        allOrders.add(o2);

        feedbacks.add(new FeedbackItem("ali", "Pure Sugarcane Juice", 5, "Very fresh and cold!"));
        feedbacks.add(new FeedbackItem("sara", "Sugarcane with Milk", 4, "Delicious taste and fast delivery."));
    }
   }
