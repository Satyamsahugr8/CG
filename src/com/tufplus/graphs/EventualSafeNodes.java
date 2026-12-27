package com.tufplus.graphs;

public class EventualSafeNodes {

    public int[] eventualSafeNodes(int V, int[][] adj) {
        return new int[]{0};
    }

    public static void main(String[] args) {
        EventualSafeNodes solution = new EventualSafeNodes();
        int V = 7;
        int[][] adj = {{1, 2},   {2, 3}, {5}, {0}, {5}, {}, {}};
        int[] result = solution.eventualSafeNodes(V, adj);
        System.out.println("Eventual Safe Nodes: " + result);
        for (int node : result) {
            System.out.print(node + " ");
        }
    }
    
}
