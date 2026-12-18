class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        int end = n * n;
        
        Queue<Integer> q = new LinkedList<>();
        boolean[] vis = new boolean[end + 1];
        
        q.add(1);
        vis[1] = true;
        int ans = 0;
        
        while (!q.isEmpty()) {
            int sz = q.size();
            
            for (int i = 0; i < sz; i++) {
                int cur = q.poll();
                
                if (cur == end) {
                    return ans;
                }
                
                for (int d = 1; d <= 6 && cur + d <= end; d++) {
                    int nxt = cur + d;
                    int val = get(board, nxt);
                    
                    if (val != -1) {
                        nxt = val;
                    }
                    
                    if (!vis[nxt]) {
                        vis[nxt] = true;
                        q.add(nxt);
                    }
                }
            }
            ans++;
        }
        
        return -1;
    }
    
    int get(int[][] b, int x) {
        int n = b.length;
        int r1 = (x - 1) / n;
        int r = n - 1 - r1;
        
        int c = (x - 1) % n;
        if (r1 % 2 == 1) {
            c = n - 1 - c;
        }
        
        return b[r][c];
    }
}