package Week7;

import java.util.ArrayList;

// Exercise 4.1: Class Thing
class Thing {
    private String name;
    private int weight;

    public Thing(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return this.name;
    }

    public int getWeight() {
        return this.weight;
    }

    @Override
    public String toString() {
        return this.name + " (" + this.weight + " kg)";
    }
}

// Exercise 4.2 - 4.5: Class Suitcase
class Suitcase {
    private int maxWeight;
    private ArrayList<Thing> things;

    public Suitcase(int maxWeight) {
        this.maxWeight = maxWeight;
        this.things = new ArrayList<Thing>();
    }

    public void addThing(Thing thing) {
        if (this.totalWeight() + thing.getWeight() <= this.maxWeight) {
            this.things.add(thing);
        }
    }

    public int totalWeight() {
        int total = 0;
        for (Thing t : this.things) {
            total += t.getWeight();
        }
        return total;
    }

    public void printThings() {
        for (Thing t : this.things) {
            System.out.println(t);
        }
    }

    public Thing heaviestThing() {
        if (this.things.isEmpty()) {
            return null;
        }
        Thing heaviest = this.things.get(0);
        for (Thing t : this.things) {
            if (t.getWeight() > heaviest.getWeight()) {
                heaviest = t;
            }
        }
        return heaviest;
    }

    @Override
    public String toString() {
        int count = this.things.size();
        String weightInfo = " (" + this.totalWeight() + " kg)";
        
        if (count == 0) {
            return "empty" + weightInfo;
        } else if (count == 1) {
            return "1 thing" + weightInfo;
        } else {
            return count + " things" + weightInfo;
        }
    }
}

// Exercise 4.6 - 4.7: Class Container
class Container {
    private int maxWeight;
    private ArrayList<Suitcase> suitcases;

    public Container(int maxWeight) {
        this.maxWeight = maxWeight;
        this.suitcases = new ArrayList<Suitcase>();
    }

    public void addSuitcase(Suitcase suitcase) {
        if (this.totalWeight() + suitcase.totalWeight() <= this.maxWeight) {
            this.suitcases.add(suitcase);
        }
    }

    public int totalWeight() {
        int total = 0;
        for (Suitcase s : this.suitcases) {
            total += s.totalWeight();
        }
        return total;
    }

    public void printThings() {
        for (Suitcase s : this.suitcases) {
            s.printThings();
        }
    }

    @Override
    public String toString() {
        return this.suitcases.size() + " suitcases (" + this.totalWeight() + " kg)";
    }
}


public class Suitcases {
    public static void main(String[] args) {
        Container container = new Container(1000);
        addSuitcasesFullOfBricks(container);
        System.out.println(container);
    }

    // Exercise 4.8: Adding bricks with increasing weight
    public static void addSuitcasesFullOfBricks(Container container) {
        for (int i = 1; i <= 100; i++) {
            Thing brick = new Thing("Brick", i);
            Suitcase suitcase = new Suitcase(100); // Limit is enough for one brick
            suitcase.addThing(brick);
            container.addSuitcase(suitcase);
        }
    }
}