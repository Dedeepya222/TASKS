class Phone {
    private int pin = 1234; 
     void unlock(int enteredPin) {
        if (enteredPin == pin) 
        System.out.println("Phone Unlocked");
        else System.out.println("Wrong PIN");
    }
}

class hi {
    public static void main(String[] args) {
        Phone p = new Phone();
        p.unlock(1234);
    }
}
