class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount+1];
        for(int i=0 ; i<coins.length ; i++){
            Arrays.fill(dp[i] , -1);
        }
        return coinCollect(0 , coins , amount , dp);
        

    }
    private int coinCollect(int i , int[] coins , int amount , int[][] dp){
        if(amount == 0){
            return 1;
        }
        if(i >= coins.length){
            return 0;
        }
        if(dp[i][amount] != -1){
            return dp[i][amount];
        }
        int pick =0;
        if(coins[i] <= amount){
            pick = coinCollect(i , coins , amount-coins[i] , dp);
        }

        int notPick = coinCollect(i+1 , coins , amount , dp);

        return dp[i][amount] = (pick + notPick);
    }
}