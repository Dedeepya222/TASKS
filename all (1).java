class Vehicle {
void start() {
System.out.println("Vehicle starts");
}
}
class Bike extends Vehicle {
void ride() {
System.out.println("Bike is riding");
}
}
class Main {
public static void main(String[] args) {
Bike v = new Bike();
v.ride();
}
}