class Solution {
    public int rec(int i, int prices[], int txn, int n, int dp[][][], int buy, int k) {

        if(i==n || txn==k) {
            return 0;
        }

        if(dp[i][buy][txn] != -1) {
            return dp[i][buy][txn];
        }

        int ans = 0;

        //-------- if i have not bought the stock currently --------

        if(buy == 0){
            int take = -prices[i] + rec(i+1, prices, txn, n, dp, 1, k);
            int notBuy = rec(i+1, prices, txn, n, dp, 0, k);
            ans = Math.max(take, notBuy);
        }

        //------------ if you already having the stock ------------
        else { 
            int sell = prices[i] + rec(i+1, prices, txn + 1, n, dp, 0, k);
            int notSell = rec(i+1, prices, txn, n, dp, 1, k);

            ans = Math.max(sell, notSell);
        }

        dp[i][buy][txn] = ans;
        return ans;
    }
    public int maxProfit(int k, int[] prices) {

        int n = prices.length;
        int dp[][][] = new int[n][2][k+1];

        for(int i=0; i<n; i++) {
            for(int j=0;j<2; j++) {
                for(int m=0;m<=k; m++) {
                    dp[i][j][m] = -1;
               }
            }
        }
        return rec(0, prices, 0, n, dp, 0, k);
    }
}