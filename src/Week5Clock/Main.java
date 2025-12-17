package Week5Clock;

// --- Step 1: The BoundedCounter from Exercise 78 ---
class BoundedCounter {
    private int value;
    private int upperLimit;

    public BoundedCounter(int upperLimit) {
        this.upperLimit = upperLimit;
        this.value = 0;
    }

    public void next() {
        if (this.value < this.upperLimit) {
            this.value++;
        } else {
            this.value = 0;
        }
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int newValue) {
        if (newValue >= 0 && newValue <= this.upperLimit) {
            this.value = newValue;
        }
    }

    @Override
    public String toString() {
        if (this.value < 10) {
            return "0" + this.value;
        }
        return "" + this.value;
    }
}

// --- Step 2: The Clock Class (Object Composition) ---
class Clock {
    private BoundedCounter hours;
    private BoundedCounter minutes;
    private BoundedCounter seconds;

    public Clock(int hoursAtBeginning, int minutesAtBeginning, int secondsAtBeginning) {
        // Initialize the three counters with their respective limits
        this.hours = new BoundedCounter(23);
        this.minutes = new BoundedCounter(59);
        this.seconds = new BoundedCounter(59);

        // Set the starting time
        this.hours.setValue(hoursAtBeginning);
        this.minutes.setValue(minutesAtBeginning);
        this.seconds.setValue(secondsAtBeginning);
    }

    public void tick() {
        // Advance seconds
        this.seconds.next();

        // Check if seconds wrapped back to 0, if so, advance minutes
        if (this.seconds.getValue() == 0) {
            this.minutes.next();

            // Check if minutes wrapped back to 0, if so, advance hours
            if (this.minutes.getValue() == 0) {
                this.hours.next();
            }
        }
    }

    @Override
    public String toString() {
        // Combines the toString results of each counter
        return hours + ":" + minutes + ":" + seconds;
    }
}

// --- Step 3: The Main Program ---
public class Main {
    public static void main(String[] args) {
        Clock clock = new Clock(23, 59, 50);

        int i = 0;
        while (i < 20) {
            System.out.println(clock);
            clock.tick();
            i++;
        }
    }
}