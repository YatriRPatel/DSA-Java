class Solution {
    public int longestCycle(int[] edges) {
        int n = edges.length;
        int[] visitTime = new int[n];
        int ans = -1;
        int time = 1;

        for (int i = 0; i < n; i++) {
            if (visitTime[i] != 0) {
                continue;
            }

            int startTime = time;
            int curr = i;

            while (curr != -1 && visitTime[curr] == 0) {
                visitTime[curr] = time++;
                curr = edges[curr];
            }

            if (curr != -1 && visitTime[curr] >= startTime) {
                ans = Math.max(ans, time - visitTime[curr]);
            }
        }

        return ans;
    }
}