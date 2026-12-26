class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        boolean[] visited = new boolean[n];
        int[] color = new int[n];

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                if (!dfs(i, 0, graph, visited, color)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean dfs(int node, int currColor, int[][] graph, boolean[] visited, int[] color) {
        visited[node] = true;
        color[node] = currColor;

        for (int neighbor : graph[node]) {
            if (!visited[neighbor]) {
                if (!dfs(neighbor, 1 - currColor, graph, visited, color)) {
                    return false;
                }
            } else if (color[neighbor] == currColor) {
                return false;
            }
        }
        return true;
    }
}