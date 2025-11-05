package Activities;

public class OutdoorActivity extends activitysuperclass {
    private String season;

    public OutdoorActivity(String name, String location, double price, String season) {
        super(name, location, price);
        this.season = season;
    }

    @Override
    public void displayInfo() {
        System.out.println("Outdoor Activity: " + getName() + ", Location: " + location + ", Price : $" + price + ", Best season: " + season);
    }
}