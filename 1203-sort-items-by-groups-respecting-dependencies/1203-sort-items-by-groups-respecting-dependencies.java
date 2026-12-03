import java.util.*;
class Solution {
    public int[] sortItems(int n, int m, int[] group,
                          List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;
                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        List<Integer> groupOrder =
            topologicalSort(groupGraph, groupIndegree);
        if (groupOrder.size() != m) {
            return new int[0];
        }
        List<List<Integer>> items = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            items.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            items.get(group[i]).add(i);
        }
        List<Integer> itemOrder =
            topologicalSort(itemGraph, itemIndegree);
        if (itemOrder.size() != n) {
            return new int[0];
        }
        List<List<Integer>> sortedItems = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            sortedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            sortedItems.get(group[item]).add(item);
        }
        List<Integer> result = new ArrayList<>();
        for (int g : groupOrder) {
            result.addAll(sortedItems.get(g));
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }
    private List<Integer> topologicalSort(
        List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}
