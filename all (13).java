class BasicPhone {
    void call() { 
    System.out.println("Calling"); }
}

class Smartphone extends BasicPhone { 
    void browse() { 
    System.out.println("Browsing Internet"); }
}

class hi {
    public static void main(String[] args) {
        Smartphone s = new Smartphone();
        s.call();   
        s.browse(); 
    }
}
