package sugarcanejuicestore;

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import static sugarcanejuicestore.Main.menuProducts;

public class Product {
    public static String resolveProductImageFile(Product p) {
        if (p == null) {
            return "pure_sugarcane.jpg";
        }
        String path = p.getImagePath();
        if (path != null && !path.trim().isEmpty()) {
            return path.trim();
        }
        String lower = p.getName().toLowerCase();
        if (lower.contains("2l") || lower.contains("family")) return "bottle_2l.jpg";
        if (lower.contains("bottle") || lower.contains("1l")) return "bottle_1l.jpg";
        if (lower.contains("frost") || lower.contains("ice")) return "extra_frost.jpg";
        if (lower.contains("ginger")) return "ginger_cane.jpg";
        if (lower.contains("milk") || lower.contains("laban")) return "milk_cane.jpg";
        if (lower.contains("mint")) return "mint_cane.jpg";
        if (lower.contains("lemon")) return "lemon_cane.jpg";
        if (lower.contains("mango")) return "mango_cane.jpg";
        if (lower.contains("banana")) return "banana_cane.jpg";
        if ("Bottle".equalsIgnoreCase(p.getCategory())) return "bottle_1l.jpg";
        if ("Mixed".equalsIgnoreCase(p.getCategory())) return "mint_cane.jpg";
        return "pure_sugarcane.jpg";
    }
                  
        public static ImageIcon getProductIcon(Product p, int width, int height) {
        String filename = resolveProductImageFile(p);
        URL url = Main.class.getResource("/sugarcanejuicestore/images/" + filename);
        if (url == null) {
            url = Main.class.getResource("/sugarcanejuicestore/images/pure_sugarcane.jpg");
        }
        if (url == null) {
            return new ImageIcon();
        }
        Image scaled = new ImageIcon(url).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }
   
   
    private int id;
    private String name;
    private double basePrice;
    private String description;
    private String imagePath;

    public Product() {
        this(0, "Unnamed", 0.0, "", "");
    }

    public Product(int id, String name, double basePrice, String description) {
        this(id, name, basePrice, description, "");
    }

    public Product(int id, String name, double basePrice, String description, String imagePath) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.description = description;
        this.imagePath = (imagePath != null) ? imagePath : "";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = (imagePath != null) ? imagePath : "";
    }

    public String getCategory() {
        return "General";
    }

    public double calculatePrice() {
        return basePrice;
    }

    public String getSummary() {
        return toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Product)) {
            return false;
        }
        Product other = (Product) obj;
        return this.id == other.id;
    }

    @Override
    public String toString() {
        return "#" + id + " - " + name + " - " + basePrice + " EGP";
    }
    
       public static Product findProductById(int id) {
        for (int i = 0; i < menuProducts.size(); i++) {
            if (menuProducts.get(i).getId() == id) {
                return menuProducts.get(i);
            }
        }
        return null;
    }

}
