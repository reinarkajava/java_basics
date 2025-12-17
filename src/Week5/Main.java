package Week5;

class Counter {
    private int value;
    private boolean check;

    // Exercise 84.1: Multiple Constructors
    
    // The "Master" Constructor
    public Counter(int startingValue, boolean check) {
        this.value = startingValue;
        this.check = check;
    }

    public Counter(int startingValue) {
        this(startingValue, false); 
    }

    public Counter(boolean check) {
        this(0, check); 
    }

    public Counter() {
        this(0, false);
    }

    public int value() {
        return this.value;
    }

    // Exercise 84.2: Overloaded Methods

    public void increase() {
        this.increase(1); // Reuses the logic from the parameterized method
    }

    public void increase(int increaseAmount) {
        if (increaseAmount >= 0) {
            this.value += increaseAmount;
        }
    }

    public void decrease() {
        this.decrease(1); 
    }

    public void decrease(int decreaseAmount) {
        if (decreaseAmount < 0) {
            return;
        }

        this.value -= decreaseAmount;

 
        if (this.check && this.value < 0) {
            this.value = 0;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Testing different constructors
        Counter c1 = new Counter(10, true);
        Counter c2 = new Counter(2, false);

        c1.decrease(15); // Should stop at 0 because check is true
        c2.decrease(15); // Should go to -13 because check is false

        System.out.println("Counter 1: " + c1.value());
        System.out.println("Counter 2: " + c2.value());
        
        c1.increase(10);
        System.out.println("Counter 1 after increase: " + c1.value());
    }
}