
class Solution {

    Map<Integer, Stack<Integer>> graph = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }

    private void dfs(int node) {

        Stack<Integer> stack = graph.get(node);

        while (stack != null && !stack.isEmpty()) {

            int next = stack.pop();

            dfs(next);
            
            result.add(new int[]{node, next});
        }
    }
}
