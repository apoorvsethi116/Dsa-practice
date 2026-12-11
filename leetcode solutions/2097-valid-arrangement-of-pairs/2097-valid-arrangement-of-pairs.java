
class Solution {
    public int[][] validArrangement(int[][] pairs) {

        // Step 1: Build adjacency list
        HashMap<Integer, ArrayDeque<Integer>> graph = new HashMap<>();

        // Step 2: Calculate indegree and outdegree
        HashMap<Integer, Integer> in = new HashMap<>();
        HashMap<Integer, Integer> out = new HashMap<>();

        for(int[] edge : pairs) {

            int u = edge[0];
            int v = edge[1];

            graph.putIfAbsent(u, new ArrayDeque<>());
            graph.get(u).add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Step 3: Find starting vertex
        int start = pairs[0][0];

        for(int node : out.keySet()) {

            int outgoing = out.getOrDefault(node, 0);
            int incoming = in.getOrDefault(node, 0);

            if(outgoing - incoming == 1) {
                start = node;
                break;
            }
        }

        // Step 4: Hierholzer's Algorithm
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> path = new ArrayList<>();

        st.push(start);

        while(!st.isEmpty()) {

            int curr = st.peek();

            if(graph.containsKey(curr) &&
               !graph.get(curr).isEmpty()) {

                int next = graph.get(curr).removeLast();
                st.push(next);

            } else {

                path.add(st.pop());
            }
        }

        // Step 5: Reverse the path
        Collections.reverse(path);

        // Step 6: Convert vertices into pairs
        int[][] ans = new int[pairs.length][2];

        for(int i = 0; i < pairs.length; i++) {

            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}
