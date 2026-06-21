abstract class Vehicle { 
 
    abstract void start(); 
 
    void stop() { 
        System.out.println("Vehicle Stopped"); 
    } 
} 
 
class Car extends Vehicle { 
 
    void start() { 
        System.out.println("Car Started"); 
    } 
} 
 
class Bike extends Vehicle { 
 
    void start() { 
        System.out.println("Bike Started"); 
    } 
} 
 
public class Main { 
 
    public static void main(String[] args) { 
 
        Vehicle v; 
 
        v = new Car(); 
        v.start(); 
 
        v = new Bike(); 
        v.start(); 
    } 
}
