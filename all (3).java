class Shape {
void category() {
System.out.println("This is a shape");
}
}
class Circle extends Shape {
void drawCircle() {
System.out.println("Drawing circle");
}
}
class Rectangle extends Shape {
void drawRectangle() {
System.out.println("Drawing rectangle");
}
}
class Main {
public static void main(String[] args) {
Circle c = new Circle();
Rectangle r = new Rectangle();
c.category();
c.drawCircle();
r.category();
r.drawRectangle();
}
}