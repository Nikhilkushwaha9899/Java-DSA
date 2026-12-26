import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Toggle_Bulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> m = new HashMap<>();
        for (int i : bulbs) {
            m.put(i, m.getOrDefault(i, 0) + 1);
        }
        bulbs.removeAll(bulbs);
        for (Map.Entry<Integer, Integer> entry : m.entrySet()) {
            if (entry.getValue() % 2 != 0) {
                bulbs.add(entry.getKey());
            }
        }
        Collections.sort(bulbs);
        return bulbs;
    }

    public static void main(String[] args) {
        Toggle_Bulbs tb = new Toggle_Bulbs();
        List<Integer> bulbs = new ArrayList<>(List.of(100, 100));
        System.out.println(tb.toggleLightBulbs(bulbs));
    }
}
