class Solution {
    public int rob(int[] arr) {
       if(arr.length==1) return arr[0];
        int n = arr.length;
        int[]dp1 = new int[n];
        int[]dp2 = new int[n];
        
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        
        int case1 = loot(arr,0,n-2,dp1);
        int case2 = loot(arr,1,n-1,dp2);
        
        return Math.max(case1,case2);
    }
    public int loot(int[]arr,int i,int end,int[]dp)
    {
        if(i>end) return 0;
        if(dp[i]!=-1) return dp[i];
        int pick = arr[i] + loot(arr,i+2,end,dp);
        int skip = loot(arr,i+1,end,dp);
        return dp[i] = Math.max(pick,skip);
    }  
}