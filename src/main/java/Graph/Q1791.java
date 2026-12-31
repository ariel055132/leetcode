package Graph;

import java.util.HashMap;
import java.util.Map;

public class Q1791 {
    /**
     * There is an undirected star graph consisting of n nodes labeled from 1 to n. A star graph is a graph where there is one center node and exactly n - 1 edges that connect the center node with every other node.
     * You are given a 2D integer array edges where each edges[i] = [ui, vi] indicates that there is an edge between the nodes ui and vi. Return the center of the given star graph.
     *
     * @param edges
     * @return
     */
    public int findCenter(int[][] edges) {
        // Count degrees with hashmap
        Map<Integer, Integer> map = new HashMap<>();
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            map.put(u, map.getOrDefault(u, 0) + 1);
            map.put(v, map.getOrDefault(v, 0) + 1);
        }
        // Find the center
        for (int node : map.keySet()) {
            if (map.get(node) == edges.length) return node;
        }
        // For never reached for valid input
        return -1;
    }
}
