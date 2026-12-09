package Dog;

import java.util.ArrayList;

public class AnimationList {

    private ArrayList<AnimatedObject> objects;

    public AnimationList() {
        objects = new ArrayList<AnimatedObject>();
    }

    public void addObject(AnimatedObject object) {
        objects.add(object);
    }

    public void rotateAll() {
        for (AnimatedObject object : objects) {
            object.rotate();
        }
    }
}