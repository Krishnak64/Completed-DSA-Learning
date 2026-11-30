class Solution {
    public int lcs(String s, int left, int right, int[][] dp) {
        if(left > right) {
            return 0;
        }

        if(left == right) {
            return 1;
        }

        if(dp[left][right] != -1) {
            return dp[left][right];
        }

        if(s.charAt(left) == s.charAt(right)) {
            dp[left][right] = 2 + lcs(s, left + 1, right - 1, dp);
            return dp[left][right];
        }

        int leftInc = lcs(s, left + 1, right, dp);
        int rightInc = lcs(s, left, right - 1, dp);

        dp[left][right] = Math.max(leftInc, rightInc);
        return dp[left][right];
    }
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        if(s == null || s.length() == 0) {
            return 0;
        }
        int dp[][] = new int[n][n];
        for(int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return lcs(s, 0, n-1, dp);
    }
}