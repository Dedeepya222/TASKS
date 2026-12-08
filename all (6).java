class Parent {
    int value = 10;
}

class Child extends Parent {
    int value = 20;

    void show() {
        System.out.println(value);       // Prints Child's value (20)
        System.out.println(super.value); // Prints Parent's value (10)
    }
}

class Main {
    public static void main(String[] args) {
        Child c = new Child();
        c.show();
    }
}