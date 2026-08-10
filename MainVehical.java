public class Mainvehical {

    public static void main(String[] args) {
        vehical vehical = new vehical();

        vehical.setTiers(4);
        vehical.setBrand("TOYOTA");
        vehical.setColor("black");
        vehical.setHorsepower(3500.0f);
        vehical.setMileage(20);

        System.out.println("Tiers: " + vehical.getTiers());
        System.out.println("Brand: " + vehical.getBrand());
        System.out.println("Color: " + vehical.getColor());
        System.out.println("Horsepower: " + vehical.getHorsepower());
        System.out.println("Mileage: " + vehical.getMileage());
        vehical vehical2 = new vehical(8, "pickup", "white", 2500.0f, 20);
        vehical2.display();
    }

}