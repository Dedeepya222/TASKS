class Grandparent {
void house() {
System.out.println("Grandparent's house");
}
}
class Parent extends Grandparent {
void car() {
System.out.println("Parent's car");
}
}
class Child extends Parent {
void cycle() {
System.out.println("Child's cycle");
}
}
class Main {
public static void main(String[] args) {
Child c = new Child();
c.house();
c.car();
c.cycle();
}
}