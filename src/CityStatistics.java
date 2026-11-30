import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashMap;

public class CityStatistics {
    private final Map<Integer, Integer> floorCounts = new LinkedHashMap<>();

    public CityStatistics() {
        for (int floor = 1; floor <= 5; floor++){
            floorCounts.put(floor, 0);
        }
    }

    public void addBuilding(int floor){
        if(floorCounts.cotainsKey(floor)) {
            floorCounts.put(floor, floorCounts.get(floor) + 1);
        }
    }
    public Map<Integer, Integer> getFloorCounts() {return Collections.unmodifiableMap(floorCounts);}
}
