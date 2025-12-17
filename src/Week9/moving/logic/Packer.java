package Week9.moving.logic;

import Week9.moving.domain.Box;
import Week9.moving.domain.Thing;
import java.util.ArrayList;
import java.util.List;

public class Packer {
    private int boxesVolume;

    public Packer(int boxesVolume) {
        this.boxesVolume = boxesVolume;
    }

    public List<Box> packThings(List<Thing> things) {
        List<Box> boxes = new ArrayList<Box>();
        
        // Start with an initial box
        Box currentBox = new Box(this.boxesVolume);
        boxes.add(currentBox);

        for (Thing thing : things) {
            // Try adding to the current box. If it fails, create a new one.
            if (!currentBox.addThing(thing)) {
                currentBox = new Box(this.boxesVolume);
                currentBox.addThing(thing);
                boxes.add(currentBox);
            }
        }
        
        return boxes;
    }
}