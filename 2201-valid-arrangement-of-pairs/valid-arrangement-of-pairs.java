
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new Stack<>()).push(p[1]);

            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        List<int[]> result = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        st.push(start);

        while (!st.isEmpty()) {
            int node = st.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                st.push(graph.get(node).pop());
            } else {
                st.pop();

                if (!st.isEmpty()) {
                    result.add(new int[]{st.peek(), node});
                }
            }
        }

        Collections.reverse(result);

        return result.toArray(new int[result.size()][]);
    }
}
