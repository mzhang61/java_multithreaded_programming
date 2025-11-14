package test4;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class CopyOnReturn {

    private final Map<String, Point> locations;

    public CopyOnReturn(Map<String, Point> locs) {
        this.locations = new HashMap<>();
        for (Map.Entry<String, Point> entry : locs.entrySet()) {
            this.locations.put(entry.getKey(), new Point(entry.getValue()));
        }
    }

    public Map<String, Point> getLocations() {
        Map<String, Point> copy = new HashMap<>();
        for (Map.Entry<String, Point> entry : locations.entrySet()) {
            copy.put(entry.getKey(), new Point(entry.getValue()));
        }
        return copy;
    }

    public static void main(String[] args) {
        Map<String, Point> original = new HashMap<>();
        original.put("Car1", new Point(10, 20));

        CopyOnReturn tracker = new CopyOnReturn(original);
        Map<String, Point> external = tracker.getLocations();
        external.get("Car1").x = 999;

        System.out.println("Inner data: " + tracker.getLocations().get("Car1"));
    }
 }
