import java.util.*;
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];
            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);
            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }
        int start = pairs[0][0];
        for (int node : out.keySet()) {
            int outDegree = out.getOrDefault(node, 0);
            int inDegree = in.getOrDefault(node, 0);
            if (outDegree - inDegree == 1) {
                start = node;
                break;
            }
        }
        List<Integer> path = new ArrayList<>();
        dfs(start, graph, path);
        Collections.reverse(path);
        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }
    private void dfs(int node,
                     Map<Integer, Stack<Integer>> graph,
                     List<Integer> path) {
        Stack<Integer> neighbors = graph.get(node);
        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.pop();
            dfs(next, graph, path);
        }
        path.add(node);
    }
}
