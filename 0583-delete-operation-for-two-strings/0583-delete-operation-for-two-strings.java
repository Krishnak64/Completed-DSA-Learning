class Solution {
    public int lcs(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        int dp[][] = new int[n+1][m+1];

        char[] schar1 = word1.toCharArray();
        char[] schar2 = word2.toCharArray();

        // bottom up
        for(int i=1;i<n+1;i++) {
           for(int j=1;j <m+1; j++) {
              if(schar1[i-1] == schar2[j-1]) {
                dp[i][j] = dp[i-1][j-1] + 1;
              }
              else {
                int ans1 = dp[i-1][j];
                int ans2 = dp[i][j-1];
                dp[i][j] = Math.max(ans1, ans2);
              }
           }
        }
        return dp[n][m];
    }
    public int minDistance(String word1, String word2) {
        int commonPart = lcs(word1, word2);
        return word1.length() + word2.length() - 2 * commonPart;
    }
}