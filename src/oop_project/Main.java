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
    public static int lastOrderId = 1000;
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

    // أصناف كل أوردر وصاحبه (بنفس ترتيب orderIds)
    public static ArrayList<String> orderEmails = new ArrayList<>();
    public static ArrayList<ArrayList<OrderLine>> orderLines = new ArrayList<>();
    public static ArrayList<String> orderReceipts = new ArrayList<>();
    public static int trackedOrderId = -1;
    // مفتاح ثابت لكل عصير حتى لو الأدمن غيّر اسمه
    public static ArrayList<String> menuJuiceKeys = new ArrayList<>();
    static int nextJuiceNumber = 1;

    public static class OrderLine implements java.io.Serializable {
        private static final long serialVersionUID = 1L;
        final String item, detail;
        final int qty;
        final double price;
        OrderLine(String item, int qty, String detail, double price) {
            this.item = item; this.qty = qty; this.detail = detail; this.price = price;
        }
    }

    // لازم البيانات تتحمل قبل إنشاء الشاشات
    static {
        if (!DataStore.load()) {   // أول تشغيل بس
            Admin();
            addUser("Popa", "popa", "01000000000", "0000", false);
            addJuice("sugarcane", "Sugarcane juice", "Sugarcane", 20, "🌿 Fresh Sugarcane Juice 🥤  Enjoy the natural sweetness and refreshing taste of freshly squeezed sugarcane juice! Made from fresh sugarcane to bring you the perfect blend of natural flavor, freshness, and sweetness in every sip.  Freshly prepared daily with love and care, giving you a delicious and refreshing experience.  Fresh Sugarcane Juice – Pure Freshness in Every Sip! 💚", true);
            addJuice("mango", "Mango juice", "Mango", 60, "🥭 Fresh Mango Juice  Enjoy the rich tropical taste of fresh mangoes! Made from ripe, juicy mangoes blended to perfection, bringing you a naturally sweet and refreshing drink. Smooth, delicious, and freshly prepared with love and care.  Fresh Mango Juice – Pure Tropical Freshness in Every Sip!", true);
            addJuice("sobia", "Sobia drink", "Sobia", 30, "🥥 Fresh Sobia  Enjoy the delicious traditional taste of Egyptian Sobya! A creamy and refreshing coconut-flavored drink, prepared with a smooth texture and a delightful sweetness. Perfectly chilled to give you a refreshing experience with every sip.  Fresh Sobia – A Taste of Tradition in Every Sip!", true);
            DataStore.save();
        }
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
     static AddEditJuice addEditJuicePage = addEditJuice;
     static AdminDashboard dashboard = new AdminDashboard();
     static AdminOrderMangement adminOrdersPage = new AdminOrderMangement();
     static MenuManagement menuManagementPage = new MenuManagement();
     static sugarcane sugarcanePage = new sugarcane();
     static JuiceDetails juiceDetailsPage = new JuiceDetails();
     static OrderHistory history =new OrderHistory();
    

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> welcome.setVisible(true));
    }

    // التنقل بين الشاشات: كل شاشة ليها نسخة واحدة
    static void go(javax.swing.JFrame from, javax.swing.JFrame to) {
        to.setLocationRelativeTo(null);
        to.setVisible(true);
        if (from != to) {
            from.setVisible(false);
        }
    }

    static void addUser(String name, String email, String phone, String password, boolean admin) {
        userNames.add(name);
        userEmails.add(email);
        userPhones.add(phone);
        userPasswords.add(password);
        userIsAdmin.add(admin);
    }

    static int findUser(String email) {
        for (int i = 0; i < userEmails.size(); i++) {
            if (userEmails.get(i).equalsIgnoreCase(email)) {
                return i;
            }
        }
        return -1;
    }

    static void addJuice(String key, String name, String category, double price, String description, boolean available) {
        menuJuiceKeys.add(key != null ? key : "custom" + (nextJuiceNumber++));
        menuJuiceNames.add(name);
        menuJuiceCategories.add(category);
        menuJuicePrices.add(price);
        menuJuiceDescriptions.add(description);
        menuJuiceAvailable.add(available);
    }

    static void removeJuice(int i) {
        int fav = favJuiceNames.indexOf(menuJuiceNames.get(i));
        if (fav != -1) {
            removeFavorite(fav);
        }
        menuJuiceKeys.remove(i);
        menuJuiceNames.remove(i);
        menuJuiceCategories.remove(i);
        menuJuicePrices.remove(i);
        menuJuiceDescriptions.remove(i);
        menuJuiceAvailable.remove(i);
    }

    static void removeFavorite(int i) {
        favJuiceNames.remove(i);
        favJuiceCategories.remove(i);
        favJuicePrices.remove(i);
        favJuiceDescriptions.remove(i);
    }

    // الزيادة على السعر الأساسي حسب الحجم
    static double sizeExtra(String key, int size) {
        double medium = 5, large = 10;
        if (key.equals("mango")) { medium = 20; large = 30; }
        if (key.equals("sobia")) { medium = 10; large = 15; }
        return size == 0 ? 0 : size == 1 ? medium : large;
    }

    static void openCustomize(javax.swing.JFrame from, int juiceIndex) {
        if (juiceIndex < 0 || !menuJuiceAvailable.get(juiceIndex)) {
            javax.swing.JOptionPane.showMessageDialog(from, "This juice is not available right now");
            return;
        }
        customizePage.open(juiceIndex);
        go(from, customizePage);
    }

    static void addToFavorites(javax.swing.JFrame from, String key) {
        int i = menuJuiceKeys.indexOf(key);
        if (i == -1) {
            javax.swing.JOptionPane.showMessageDialog(from, "This juice is not available right now");
            return;
        }
        addFavorite(i);
        javax.swing.JOptionPane.showMessageDialog(from, menuJuiceNames.get(i) + " added to favorites");
    }

    static void clearCart() {
        items.clear();
        quantities.clear();
        details.clear();
        prices.clear();
        totals.clear();
        promoCode = "";
        discountRate = 0.0;
        deliveryTime = "ASAP";
        Notes = "None";
        calculateTotals();
    }

    static int placeOrder() {
        calculateTotals();
        int id = lastOrderId + 1;
        int user = findUser(currentUserEmail);
        String customer = isGuest || user == -1 ? "Guest" : userNames.get(user);
        ArrayList<OrderLine> lines = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            lines.add(new OrderLine(items.get(i), quantities.get(i), details.get(i), prices.get(i)));
        }
        
        addOrderRecord(id, customer, java.time.LocalDate.now().toString(), grandTotal, "Received");
        orderEmails.set(orderEmails.size() - 1, isGuest ? "" : currentUserEmail);
        orderLines.set(orderLines.size() - 1, lines);
        orderReceipts.set(orderReceipts.size() - 1, Receipt.buildReceiptText());
        addPendingOrder(id);
        trackedOrderId = id;
        clearCart();
        DataStore.save();
        return id;
    }

    static String describeOrder(int idx) {
        String text = "";
        for (OrderLine l : orderLines.get(idx)) {
            text += "\n- " + l.item + " x" + l.qty + " (" + l.detail + ")";
        }
        return text;
    }

    static void logout(javax.swing.JFrame from) {
        clearCart();
        currentUserEmail = "";
        currentUserpass = "";
        isAdmin = false;
        isGuest = false;
        trackedOrderId = -1;
        favJuiceNames.clear();
        favJuiceCategories.clear();
        favJuicePrices.clear();
        favJuiceDescriptions.clear();
        deliveryAddress = "No address selected";
        deliveryPhone = "";
        go(from, welcome);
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
 orderEmails.add("");
 orderLines.add(new ArrayList<>());
 orderReceipts.add("");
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
        if (idx == -1 || orderStatuses.get(idx).equals("Delivered") || orderStatuses.get(idx).equals("Cancelled")) {
            return false;
        }
        orderStatuses.set(idx, "Cancelled");
        pendingOrderIds.remove(Integer.valueOf(orderId));
        DataStore.save();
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