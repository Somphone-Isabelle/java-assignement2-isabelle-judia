package Activities;

import java.util.ArrayList;

public class FirstApp {
    public static void main(String[] args){
        activitysuperclass.welcomeMessage();

        try {
            ArrayList<activitysuperclass> activities = new ArrayList<>();
            activities.add(new OutdoorActivity("CN Tower Edge Walk", "Downtown", 195.0, "Summer"));
            activities.add(new OutdoorActivity("Ice Skating at Nathan Phillips Square", "City Hall", 0.0, "Winter"));
            activities.add(new OutdoorActivity("Toronto Islands Kayaking", "Harbourfront", 40.0, "Summer"));


            for (activitysuperclass act : activities) {
                act.displayInfo();
                System.out.println(act.getName() + " at " + act.location + "\n");
            }
        }catch (Exception e) {
            System.out.println("Error" + e.getMessage());

        }
    }

}