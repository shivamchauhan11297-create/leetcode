import java.util.*;

class Solution {

    public int[] sortItems(
            int n,
            int m,
            int[] group,
            List<List<Integer>> beforeItems) {

        // Give every ungrouped item its own group
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build item and group graphs
        for (int i = 0; i < n; i++) {

            for (int before : beforeItems.get(i)) {

                // before -> i
                itemGraph[before].add(i);
                itemIndegree[i]++;

                int g1 = group[before];
                int g2 = group[i];

                // Different groups -> group dependency
                if (g1 != g2) {
                    groupGraph[g1].add(g2);
                    groupIndegree[g2]++;
                }
            }
        }

        // Topological sort groups
        List<Integer> groupOrder =
                topologicalSort(groupGraph, groupIndegree);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Topological sort items
        List<Integer> itemOrder =
                topologicalSort(itemGraph, itemIndegree);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Put items into their groups
        List<Integer>[] itemsInGroup = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            itemsInGroup[i] = new ArrayList<>();
        }

        for (int item : itemOrder) {
            itemsInGroup[group[item]].add(item);
        }

        // Build final answer
        int[] answer = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : itemsInGroup[g]) {
                answer[index++] = item;
            }
        }

        return answer;
    }

    private List<Integer> topologicalSort(
            List<Integer>[] graph,
            int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < graph.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {

            int current = queue.poll();
            order.add(current);

            for (int next : graph[current]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}