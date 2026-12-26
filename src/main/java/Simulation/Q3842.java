package Simulation;

import java.util.ArrayList;
import java.util.List;

public class Q3842 {
    /**
     * You are given an array bulbs of integers between 1 and 100.
     * There are 100 light bulbs numbered from 1 to 100. All of them are switched off initially.
     * For each element bulbs[i] in the array bulbs:
     * 1. If the bulbs[i]th light bulb is currently off, switch it on.
     * 2. Otherwise, switch it off.
     * Return the list of integers denoting the light bulbs that are on in the end, sorted in ascending order. If no bulb is on, return an empty list.
     *
     * 1. Set up the state
     * 2. Flip the bulbs
     * 3. Collect the results
     *
     * @param bulbs
     * @return
     */
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        boolean[] lightBulbs = new boolean[101]; // Initialized value is false
        for (int bulb : bulbs) {
            lightBulbs[bulb] = !lightBulbs[bulb];
        }
        for (int i = 1; i <= 100; i++) {
            if (lightBulbs[i] == true) {
                list.add(i);
            }
        }
        return list;
    }
}
