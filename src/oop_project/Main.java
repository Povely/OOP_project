package oop_project;

import java.util.ArrayList;

public class Main {

    public static boolean isGuest = false;
public static boolean isAdmin = false;
    // بيانات الأوردر
    public static ArrayList<String> items = new ArrayList<>();
    public static ArrayList<Integer> quantities = new ArrayList<>();
    public static ArrayList<String> details = new ArrayList<>();
    public static ArrayList<Double> prices = new ArrayList<>();
    public static ArrayList<Double> totals = new ArrayList<>();
    
 public static ArrayList<Integer> orderIds = new ArrayList<>();
public static ArrayList<String> orderCustomers = new ArrayList<>();
public static ArrayList<String> orderDates = new ArrayList<>();
public static ArrayList<Double> orderTotals = new ArrayList<>();
public static ArrayList<String> orderStatuses = new ArrayList<>();
public static ArrayList<Integer> pendingOrderIds = new ArrayList<>();
    // بيانات إدارة العصائر (Add / Edit Juice)
    public static ArrayList<String> menuJuiceNames = new ArrayList<>();
    public static ArrayList<String> menuJuiceCategories = new ArrayList<>();
    public static ArrayList<Double> menuJuicePrices = new ArrayList<>();
    public static ArrayList<String> menuJuiceDescriptions = new ArrayList<>();
    public static ArrayList<Boolean> menuJuiceAvailable = new ArrayList<>();
    public static ArrayList<String> menuJuiceImages = new ArrayList<>();
    
    public static ArrayList<String> feedbackList = new ArrayList<>();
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
    public static int lastOrderId = 1001;
    public static String lastReceiptText = "";

    // بيانات الحسابات والـ Admin
    public static ArrayList<String> userNames = new ArrayList<>();
    public static ArrayList<String> userEmails = new ArrayList<>();
    public static ArrayList<String> userPhones = new ArrayList<>();
    public static ArrayList<String> userPasswords = new ArrayList<>();
    public static ArrayList<Boolean> userIsAdmin = new ArrayList<>();
public static ArrayList<String> favJuiceNames = new ArrayList<>();
public static ArrayList<String> favJuiceCategories = new ArrayList<>();
public static ArrayList<Double> favJuicePrices = new ArrayList<>();
public static ArrayList<String> favJuiceDescriptions = new ArrayList<>();
    public static ArrayList<String> feedcomment = new ArrayList<>();
        public static ArrayList<String> feedcat = new ArrayList<>();
   
       public static ArrayList<String> feedrate = new ArrayList<>();
public static void addFavorite(int i) {
    if (i < 0 || i >= menuJuiceNames.size()) {
        return;
    }
   
    if (favJuiceNames.contains(menuJuiceNames.get(i))) {
        return;
    }
    favJuiceNames.add(menuJuiceNames.get(i));
    favJuiceCategories.add(menuJuiceCategories.get(i));
    favJuicePrices.add(menuJuicePrices.get(i));
    favJuiceDescriptions.add(menuJuiceDescriptions.get(i));
}

    public static String currentUserEmail = "";
     public static String currentUserpass = "";
 

    static Bill_Summary billpage = new Bill_Summary();;
    static CreateAccount_screen createAccountPage = new CreateAccount_screen();
    static Delivery_Time_and_Notes deliveryPage= new Delivery_Time_and_Notes();
    static Favorites_screen favoritesPage = new Favorites_screen();
    static ForgotPassword_screen forgotPasswordPage = new ForgotPassword_screen();
    static HelpAbout_screen helpAboutPage = new HelpAbout_screen();
    static Login_screen loginPage= new Login_screen();
    static Order_Confirmation orderConfirmationPage = new Order_Confirmation();
    static Payment_Method paymentMethodPage= new Payment_Method();
    static Profile_screen profilePage = new Profile_screen();
    static Receipt receiptPage = new Receipt();
    static Review_and_Place_Order reviewOrderPage = new Review_and_Place_Order();
    static Welcome welcome= new Welcome();
    static address addresspage = new address();
    static cart        Cart = new cart();
    static combo  Combo = new combo();;
    static customize  customizePage = new customize();
    static home   homePage = new home();
    static mango mangoPage = new mango();
    static menu  menuPage = new menu();;
    static promo promopage = new promo();;
    static saved_address savedAddressPage= new saved_address();
    static settings_screen setting = new settings_screen();
    static sobia sobiaPage = new sobia();;
    static AddEditJuice addEditJuice = new AddEditJuice();;
    static OrderTracking ordertrackingpage=new OrderTracking();
    static RatingFeedback RatingFeedback=new RatingFeedback(); 
  //   static MenuManagement menuManagementPage = new MenuManagement();
     static AddEditJuice addEditJuicePage = new AddEditJuice();
     static AdminDashboard dashboard = new AdminDashboard();
     static OrderHistory history =new OrderHistory();
    

    public static void main(String[] args) {
        Admin();
        addOrder("Item 1", 1, "Details 1", 10.0);
        addOrder("Item 2", 2, "Details 2", 5.0);
userEmails.add("popa");
userPasswords.add("0000");
        javax.swing.SwingUtilities.invokeLater(() -> {
                      welcome.setVisible(true);
        });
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
        if (billpage != null) {
            billpage.refreshSummary();
        }
    }

public static void addOrderRecord(int id, String customer, String date, double total, String status) {
    orderIds.add(id);
    orderCustomers.add(customer);
    orderDates.add(date);
    orderTotals.add(total);
    orderStatuses.add(status);
    if (id > lastOrderId) {
        lastOrderId = id;
    }
}
public static void addPendingOrder(int orderId) {
    if (!pendingOrderIds.contains(orderId)) {
        pendingOrderIds.add(orderId);
    }
}

public static boolean cancelOrder(int orderId) {
    int idx = orderIds.indexOf(orderId);
    if (idx != -1 && "Delivered".equalsIgnoreCase(orderStatuses.get(idx))) {
        return false;
    }
    if (idx != -1) {
        orderIds.remove(idx);
        if (idx < orderCustomers.size()) orderCustomers.remove(idx);
        if (idx < orderDates.size()) orderDates.remove(idx);
        if (idx < orderTotals.size()) orderTotals.remove(idx);
        if (idx < orderStatuses.size()) orderStatuses.remove(idx);
    }
    pendingOrderIds.remove(Integer.valueOf(orderId));
    return true;
}

    public static void calculateTotals() {
        double sum = 0.0;
        int count = Math.min(items.size(), Math.min(prices.size(), quantities.size()));
        for (int i = 0; i < count; i++) {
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

    public static void Admin() {
        if (userEmails.isEmpty()) {
            userNames.add("Admin");
            userEmails.add("admin");
            userPhones.add("010");
            userPasswords.add("123");
            userIsAdmin.add(true);
        }
    }
}