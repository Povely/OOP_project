package sugarcanejuicestore;

import javax.swing.JOptionPane;
import static sugarcanejuicestore.Main.users;

public class User {
    private String username;
    private String password;
    private String phone;
    

    public User() {
        this("", "", "");
    }

    public User(String username, String password, String phone) {
        this.username = username;
        this.password = password;
        this.phone = phone;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole() {
        return "User";
    }

    public boolean checkCredentials(String u, String p) {
        return this.username.equals(u) && this.password.equals(p);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof User)) {
            return false;
        }
        User other = (User) obj;
        return this.username.equalsIgnoreCase(other.username);
    }

    @Override
    public String toString() {
        return getRole() + " | Username: " + username + " | Phone: " + phone;
    }
     public static User loginUser(String username, String password) {
        String cleanUser = username.trim();
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            if (u.checkCredentials(cleanUser, password)) {
                return u;
            }
        }
        return null;
    }
         public static boolean isUsernameTaken(String username) {
        String clean = username.trim();
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equalsIgnoreCase(clean)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isValidPhone(String phone) {
        String p = phone.trim();
        if (p.length() < 11 || p.length() > 11) {
            return false;
        }
        for (int i = 0; i < p.length(); i++) {
            if (!Character.isDigit(p.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    
}





 class Admin extends User {
        public Admin() {
        super();
    
    }

    public Admin(String username, String password, String phone) {
        super(username, password, phone);
     
    }

    @Override
    public String getRole() {
        return "Admin";
    }

}

 class Customer extends User {
    private String address;
    private int ordersCount;

    public Customer() {
        super();
        this.address = "Cairo, Main Street, 1";
       
    }

    public Customer(String username, String password, String phone, String address) {
        super(username, password, phone);
        this.address = address;
       
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getOrdersCount() {
        return ordersCount;
    }

    public void setOrdersCount(int ordersCount) {
        this.ordersCount = ordersCount;
    }

    public void incrementOrdersCount() {
        this.ordersCount = this.ordersCount + 1;
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    @Override
    public String toString() {
        return super.toString() + " | Address: " + address + " | Orders: " + ordersCount;
    }
}
