package Simulation;

/**
 * There are n bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.
 * On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the ith round, you toggle every i bulb. For the nth round, you only toggle the last bulb.
 * Return the number of bulbs that are on after n rounds.
 */
public class Q319 {
    /**
     * Brute Force Approach (TLE)
     * Simulate the toggle and count the bulbs that are on
     *
     * @param n
     * @return
     */
    public int bulbSwitch(int n) {
        int result = 0;
        boolean[] bulbs = new boolean[n + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                bulbs[j] = !bulbs[j];
            }
        }
        for (int i = 1; i <= n; i++) {
            if (bulbs[i]) {
                result++;
            }
        }

        return result;
    }
}
