import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> graph = new HashMap<>();

        Map<Integer, Integer> inDegree = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();

        // Build directed graph
        for (int[] pair : pairs) {

            int start = pair[0];
            int end = pair[1];

            graph.putIfAbsent(start, new ArrayDeque<>());
            graph.get(start).add(end);

            outDegree.put(start, outDegree.getOrDefault(start, 0) + 1);
            inDegree.put(end, inDegree.getOrDefault(end, 0) + 1);
        }

        // Find starting node
        int startNode = pairs[0][0];

        for (int node : outDegree.keySet()) {

            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);

            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        // Hierholzer's Algorithm
        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(startNode);

        while (!stack.isEmpty()) {

            int current = stack.peek();

            if (graph.containsKey(current) &&
                !graph.get(current).isEmpty()) {

                int next = graph.get(current).poll();
                stack.push(next);

            } else {

                path.add(stack.pop());
            }
        }

        // Reverse the path
        Collections.reverse(path);

        // Convert vertices into pairs
        int[][] answer = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            answer[i][0] = path.get(i);
            answer[i][1] = path.get(i + 1);
        }

        return answer;
    }
}