class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        path.add(0);
        dfs(graph, 0, path, ans);
        return ans;
    }

    public void dfs(int[][] graph, int curr, List<Integer> path, List<List<Integer>> ans) {
        if (curr == graph.length - 1) {
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int next : graph[curr]) {
            path.add(next);
            dfs(graph, next, path, ans);
            path.remove(path.size() - 1);
        }
    }
}