package hu.szamalk.model;

import hu.szamalk.model.item.Item;
import java.util.LinkedHashMap;
import java.util.Map;

public class Inventory {
    // item name -> how many; the order is the order of pickup
    private final Map<String, Integer> stacks = new LinkedHashMap<>();

    public void add(Item item) {
        String name = item.getName();
        stacks.put(name, stacks.getOrDefault(name, 0) + 1);
    }

    public Map<String, Integer> getStacks() {
        return stacks;
    }
}
