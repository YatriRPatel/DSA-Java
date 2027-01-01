class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] vis = new int[n];
        List<Integer> ans = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            if (dfs(i, graph, vis)) {
                ans.add(i);
            }
        }
        
        return ans;
    }
    
    private boolean dfs(int node, int[][] graph, int[] vis) {
        if (vis[node] != 0) {
            return vis[node] == 2;
        }
        
        vis[node] = 1;
        
        for (int next : graph[node]) {
            if (!dfs(next, graph, vis)) {
                return false;
            }
        }
        
        vis[node] = 2;
        return true;
    }
}