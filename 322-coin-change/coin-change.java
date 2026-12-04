class Solution {
    public int coinChange(int[] coins, int amount) {
        
        int[][] dp = new int[coins.length][amount+1];
        for(int i=0 ; i<coins.length ; i++){
            Arrays.fill(dp[i] , -1);
        }
        int ans = coinCollect(0 , coins , amount , dp);
        return ans >= 100000 ? -1 : ans;         
    }
    private int coinCollect(int i , int[] coins , int amount , int[][] dp){
        if(amount == 0){
            return 0;
        }
        if(i >= coins.length){
            return 100000;
        }
        if(dp[i][amount] != -1){
            return dp[i][amount];
        }
        int pick = 100000;
        if(coins[i] <= amount){
            pick = 1 + coinCollect(i , coins , amount-coins[i] , dp);
        }
        
        int notPick = coinCollect(i+1 , coins , amount , dp);
        return dp[i][amount] = Math.min(pick , notPick);
    }
}