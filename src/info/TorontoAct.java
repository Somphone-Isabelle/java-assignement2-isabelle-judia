package info;

public class TorontoAct implements TorontoInfo {

    @Override
    public void showTopPlaces() {
        System.out.println("Best places in Toronto:");
        System.out.println("- CN Tower");
        System.out.println("- Ripley's Aquarium");
        System.out.println("- Royal Ontario Museum");
        System.out.println("- Riverdale Park");
        System.out.println("- Distillery District");

    }

    @Override
    public void DateAvailable() {
        System.out.println("Dates Availables: ");
        System.out.println("- Monday 15th November");
        System.out.println("- Thurday 27th November");
        System.out.println("- Friday 4th December");



    }

}