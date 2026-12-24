class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> ans = new ArrayList<>();
        int m = heights.length;
        int n = heights[0].length;
        
        boolean[][] pac = new boolean[m][n];
        boolean[][] atl = new boolean[m][n];
        
        for (int i = 0; i < m; i++) {
            dfs(heights, pac, i, 0, heights[i][0]);
            dfs(heights, atl, i, n - 1, heights[i][n - 1]);
        }
        
        for (int j = 0; j < n; j++) {
            dfs(heights, pac, 0, j, heights[0][j]);
            dfs(heights, atl, m - 1, j, heights[m - 1][j]);
        }
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pac[i][j] && atl[i][j]) {
                    ans.add(Arrays.asList(i, j));
                }
            }
        }
        
        return ans;
    }
    
    public void dfs(int[][] heights, boolean[][] vis, int i, int j, int prev) {
        if (i < 0 || i >= heights.length || j < 0 || j >= heights[0].length || vis[i][j] || heights[i][j] < prev) {
            return;
        }
        
        vis[i][j] = true;
        
        dfs(heights, vis, i + 1, j, heights[i][j]);
        dfs(heights, vis, i - 1, j, heights[i][j]);
        dfs(heights, vis, i, j + 1, heights[i][j]);
        dfs(heights, vis, i, j - 1, heights[i][j]);
    }
}