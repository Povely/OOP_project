package sugarcanejuicestore;

import static sugarcanejuicestore.Main.promoCodes;

public class PromoCode {

    
    private String code;
    private double discountPercent;
    private boolean active;

    public PromoCode(String code, double discountPercent, boolean active) {
        this.code = code;
        this.discountPercent = discountPercent;
        this.active = active;
    }

    public String getCode() {
        return code;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        String state ="";
        if (active){
            state = "Active"; }else
        {state ="Inactive";
        }
        return code + " (" + discountPercent + "% OFF) - [" + state + "]";
    }
       public static PromoCode findPromo(String code) {
        String clean = code.trim();
        for (int i = 0; i < promoCodes.size(); i++) {
            if (promoCodes.get(i).getCode().equalsIgnoreCase(clean)) {
                return promoCodes.get(i);
            }
        }
        return null;
    }
}
