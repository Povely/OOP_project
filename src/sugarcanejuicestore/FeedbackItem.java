package sugarcanejuicestore;

public class FeedbackItem {
    private String username;
    private String drinkName;
    private int rating;
    private String comment;

    public FeedbackItem(String username, String drinkName, int rating, String comment) {
        this.username = username;
        this.drinkName = drinkName;
        this.rating = rating;
        this.comment = comment;
    }

    public String getUsername() {
        return username;
    }

    public String getDrinkName() {
        return drinkName;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }

    @Override
    public String toString() {
        return "[" + rating + "/5] " + drinkName + " by " + username + ": " + comment;
    }
}
