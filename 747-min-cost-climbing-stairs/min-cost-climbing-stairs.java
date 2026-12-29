class Solution {
    static int[]dp;
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        dp = new int[n];
        Arrays.fill(dp,-1);
        return Math.min( minCost(cost,0) , minCost(cost,1) );
    }
    public int minCost(int []cost,int i){
        if(i>=cost.length) return 0;
        if(dp[i]!=-1) return dp[i];
        return dp[i] = cost[i] + Math.min( minCost(cost,i+1) , minCost(cost,i+2) );
    }
}