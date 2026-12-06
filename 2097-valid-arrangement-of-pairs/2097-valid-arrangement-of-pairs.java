
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        // Adjacency list
        Map<Integer, Deque<Integer>> graph = new HashMap<>();

        // In-degree and out-degree
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build graph
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : out.keySet()) {
            int outDegree = out.getOrDefault(node, 0);
            int inDegree = in.getOrDefault(node, 0);

            if (outDegree - inDegree == 1) {
                start = node;
                break;
            }
        }

        // Hierholzer's DFS
        List<Integer> path = new ArrayList<>();
        dfs(start, graph, path);

        // Reverse the path
        Collections.reverse(path);

        // Build answer
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    private void dfs(int node,
                     Map<Integer, Deque<Integer>> graph,
                     List<Integer> path) {

        Deque<Integer> neighbors = graph.get(node);

        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.pollFirst();
            dfs(next, graph, path);
        }

        path.add(node);
    }
}
