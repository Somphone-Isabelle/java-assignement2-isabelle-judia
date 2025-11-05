package Activities;

public class activitysuperclass {
    private String name;
    public String location;
    protected double price;


    public activitysuperclass() {
        this.name = "Unknown";
        this.location = "Unknown";
        this.price = 0.0;
    }

    public activitysuperclass(String name, String location, double price) {
        this.name = name;
        this.location = location;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void displayInfo() {
        System.out.println("Activity: " + name + ", Location: " + location + ", Price: $" + price);
    }

    public static void welcomeMessage() {
        System.out.println("Superb activities in Toronto !");
    }

}