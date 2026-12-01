class Solution {
    public int[][] lcsTab(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
         
        int dp[][] = new int[n+1][m+1];

        // initialization with -1
        // i for str1 and j for str
        for(int i=0;i<n+1;i++) {
            for(int j=0;j<m+1;j++) {
                if(i == 0 || j == 0) {
                    dp[i][j] = 0;
                }
            }
        }

        for(int i=1;i<n+1;i++) {
            for(int j=1; j<m+1; j++) {
                if(str1.charAt(i-1) == str2.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1] + 1;
                }
                else {
                    int ans1 = dp[i-1][j];
                    int ans2 = dp[i][j-1];
                    dp[i][j] = Math.max(ans1, ans2);
                }
            }
        }
        return dp;
    }
    public String shortestCommonSupersequence(String str1, String str2) {
        int dp[][] = lcsTab(str1, str2);
        int n = dp.length;
        int m = dp[0].length;

        int i = n - 1;
        int j = m - 1;
        StringBuilder sb = new StringBuilder();
        while(i > 0 && j > 0) {
            if(str1.charAt(i-1) == str2.charAt(j-1)) {
                sb.append(str1.charAt(i-1));
                i--;
                j--;
            } else if(dp[i-1][j] > dp[i][j-1]) {
                sb.append(str1.charAt(i-1));
                i--;
            } else {
                sb.append(str2.charAt(j-1));
                j--;
            }
        }

        while(i > 0){
            sb.append(str1.charAt(i-1));
            i--;
        }

        while(j > 0) {
            sb.append(str2.charAt(j-1));
            j--;
        }

        return sb.reverse().toString();
    }
}