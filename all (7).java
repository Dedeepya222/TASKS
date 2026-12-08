class Parent {
    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {
    Child() {
        super(); // Inserted automatically by Java if omitted
        System.out.println("Child constructor");
    }
}

class Main {
    public static void main(String[] args) {
        Parent p = new Child();
    }
}