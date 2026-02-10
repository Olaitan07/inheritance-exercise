package exercise2;

public class Truck extends Vehicle{
    public static void main(String[] args) {
        Truck newTruck = new Truck();
        newTruck.color = "Blue";
        newTruck.brand = "Ford";
        System.out.println("Truck color: " + newTruck.color);
        System.out.println("Truck brand: " + newTruck.brand);
        newTruck.move();
    }
}
