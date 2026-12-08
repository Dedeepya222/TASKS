abstract class Vehicle {
abstract void start();
}
class Bike extends Vehicle {
void start() {
System.out.println("Bike started");
}
}
class Main {
public static void main(String[] args) {
Bike v = new Bike();
v.start();
}
}