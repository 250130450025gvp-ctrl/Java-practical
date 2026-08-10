public class vehical {

    private int tiers;
    private String brand;
    private String color;
    private float horsepower;
    private int mileage;

    public int getTiers() {
        return tiers;
    }

    public void setTiers(int tiers) {
        this.tiers = tiers;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public float getHorsepower() {
        return horsepower;
    }

    public void setHorsepower(float horsepower) {
        this.horsepower = horsepower;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }
   


    public vehical(){

   }
    public vehical(int tiers, String brand, String color, float horsepower, int mileage) {
        this.tiers = tiers;
        this.brand = brand;
        this.color = color;
        this.horsepower = horsepower;
        this.mileage = mileage;
    }


    public void display() {
        System.out.println("Tiers: " + tiers);
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Horsepower: " + horsepower);
        System.out.println("Mileage: " + mileage);
    }


}