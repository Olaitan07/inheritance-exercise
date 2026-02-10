package exercise2;

public class Bike extends Vehicle {
    public static void main(String[] args) {
        Bike newBike = new Bike();
        newBike.color = "Red";
        newBike.brand = "Honda";
        System.out.println("Bike color: " + newBike.color);
        System.out.println("Bike brand: " + newBike.brand);
        newBike.move();

    }
}
