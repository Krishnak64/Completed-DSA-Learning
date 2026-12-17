class Solution {
    // Memoization table: -1 = unvisited, 0 = false, 1 = true
    private int[][] memoPal;

    public boolean isPalindrome(int i, int j, String s) {
        if (i >= j) return true;
        
        // If we already calculated this substring, return the cached result
        if (memoPal[i][j] != -1) {
            return memoPal[i][j] == 1;
        }

        if (s.charAt(i) != s.charAt(j)) {
            memoPal[i][j] = 0; // Cache as false
            return false;
        }
        
        boolean result = isPalindrome(i + 1, j - 1, s);
        memoPal[i][j] = result ? 1 : 0; // Cache the result
        return result;
    }

    public int minCut(String s) {
        int n = s.length();
        if (n <= 1) return 0;

        // Initialize the memoization table with -1
        memoPal = new int[n][n];
        for (int[] row : memoPal) {
            Arrays.fill(row, -1);
        }

        int dp[] = new int[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            int mini = Integer.MAX_VALUE;
            for (int k = i; k < n; k++) {
                if (isPalindrome(i, k, s)) {
                    int x = 1 + dp[k + 1];
                    mini = Math.min(mini, x);
                }
            }
            dp[i] = mini;
        }
        
        return dp[0] - 1;
    }
}