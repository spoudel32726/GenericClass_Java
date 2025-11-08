// Abstract base class representing a generic vehicle
abstract class Vehicle {
    protected String model;

    public Vehicle(String model) {
        this.model = model;
    }

    // Abstract method: Subclasses must override to define forward motion
    public abstract void forward();

    // Abstract method: Subclasses must override to define reverse motion
    public abstract void reverse();

    // Common method (not overridden here, but could be)
    public void displayInfo() {
        System.out.println("Vehicle Model: " + model);
    }
}

// SUV subclass: Overrides for off-road, slower movement
class SUV extends Vehicle {
    public SUV(String model) {
        super(model);
    }

    @Override
    public void forward() {
        System.out.println(model + " SUV crawls forward steadily over rough terrain.");
    }

    @Override
    public void reverse() {
        System.out.println(model + " SUV backs up cautiously with high ground clearance.");
    }
}

// SportsCar subclass: Overrides for high-speed, agile movement
class SportsCar extends Vehicle {
    public SportsCar(String model) {
        super(model);
    }

    @Override
    public void forward() {
        System.out.println(model + " SportsCar accelerates forward with turbo boost!");
    }

    @Override
    public void reverse() {
        System.out.println(model + " SportsCar reverses sharply for quick maneuvers.");
    }
}

// Hybrid subclass: Overrides for eco-friendly, efficient movement
class Hybrid extends Vehicle {
    public Hybrid(String model) {
        super(model);
    }

    @Override
    public void forward() {
        System.out.println(model + " Hybrid switches to electric mode and glides forward efficiently.");
    }

    @Override
    public void reverse() {
        System.out.println(model + " Hybrid reverses quietly on battery power.");
    }
}

// Demo class to show polymorphism
public class VehicleDemo {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new SUV("Ford Explorer"),
                new SportsCar("Porsche 911"),
                new Hybrid("Toyota Prius")
        };

        for (Vehicle v : vehicles) {
            v.displayInfo();
            v.forward();
            v.reverse();
            System.out.println(); // Blank line for readability
        }
    }
}