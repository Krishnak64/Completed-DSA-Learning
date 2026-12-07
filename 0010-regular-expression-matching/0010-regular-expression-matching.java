class Solution {
    public boolean isMatching(String s, String p) {
        int n = s.length();
        int m = p.length();

        boolean dp[][] = new boolean[n+1][m+1];

        // initialization
        dp[0][0] = true;

        // pattern = ""
        for(int i=1;i<n+1;i++) {
            dp[i][0] = false;
        }

        // s = ""
        for(int j=1; j<m+1;j++) {
            if(p.charAt(j-1) == '*' ) {
                dp[0][j] = dp[0][j-2];
            }
        }

        // bottom up
        for(int i=1;i<n+1;i++) {
            for(int j=1;j<m+1;j++) {
                // Case -> ith char == jth char || jth char == '?'
                if(p.charAt(j-1) == '*') {
                    // Zero occurrence
                    dp[i][j] = dp[i][j-2];

                    // One or more occurrences
                    if(p.charAt(j-2) == '.' ||
                       p.charAt(j-2) == s.charAt(i-1)) {

                        dp[i][j] = dp[i][j] || dp[i-1][j];
                    }
                } 
                else if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j - 1) == '.') {
                    dp[i][j] = dp[i-1][j-1];
                }  
                else { // char which is not matching
                    dp[i][j] = false;
                }
            }
        }

        // final ans -- string -> n, pattern -> m
        return  dp[n][m];

    }
    public boolean isMatch(String s, String p) {
        return isMatching(s,p);
    }
}