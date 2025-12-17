package Week9.moving.domain;
import java.util.ArrayList;
import java.util.List;

public class Box implements Thing {
    private int maximumCapacity;
    private List<Thing> contents;

    public Box(int maximumCapacity) {
        this.maximumCapacity = maximumCapacity;
        this.contents = new ArrayList<Thing>();
    }

    public boolean addThing(Thing thing) {
        if (this.getVolume() + thing.getVolume() <= this.maximumCapacity) {
            this.contents.add(thing);
            return true;
        }
        return false;
    }

    @Override
    public int getVolume() {
        int totalVolume = 0;
        for (Thing thing : contents) {
            totalVolume += thing.getVolume();
        }
        return totalVolume;
    }
}