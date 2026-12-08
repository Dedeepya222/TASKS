class Father {
    void skill() {
        System.out.println("Driving");
    }
}

interface Mother {
    void talent();
}

class Child extends Father implements Mother {
    public void talent() {
        System.out.println("Singing");
    }
}

class Main {
    public static void main(String[] args) {
        Child c = new Child();
        c.skill();
        c.talent();
    }
}