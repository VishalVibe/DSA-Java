class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for(int n : nums){
            sum += n;
        }
        int offset = sum;
        int[][] dp = new int[nums.length][2*sum + 1];
        for(int i=0 ; i<dp.length ; i++){
            Arrays.fill(dp[i] , -1);
        }
        return totalWays(nums.length-1 , nums , target , 0 , dp , offset);
    }
    private int totalWays(int i , int[] nums , int target , int result , int[][] dp , int offset){
        if(i<0){
            return target == result ? 1 : 0;
        }
        int jIndex = offset + result;
        if(dp[i][jIndex] != -1){
            return dp[i][jIndex];
        }
        

        int add = totalWays(i-1 , nums , target , result + nums[i] , dp , offset);
        int sub = totalWays(i-1 , nums , target , result- nums[i] , dp , offset);
        return dp[i][jIndex] =  add + sub;
    }
}