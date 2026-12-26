import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();

        Map<Integer, Integer> values = new HashMap<>();

        for (Integer num : bulbs) {
            values.put(num, values.getOrDefault(num, 0) + 1);
        }

        for (Integer num : values.keySet()) {
            if (values.get(num) % 2 != 0) {
                list.add(num);
            }
        }

        Collections.sort(list);
        return list;
    }
}