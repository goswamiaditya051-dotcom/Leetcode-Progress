class Solution {
    public int findMiddleIndex(int[] arr) {
        int n = arr.length;
        int[]pre = new int[n];
        pre[0] = arr[0];
        // Creating the prefix sum 
        for(int i = 1; i<n; i++)
        {
            pre[i] = pre[i-1] + arr[i];
        }
        // Creating the suffix sum
        int[]suff = new int[n];
        suff[n-1] = arr[n-1];

        for(int i = n-2; i>=0; i--)
        {
            suff[i] = suff[i+1] + arr[i];
        }

        for(int i = 0; i<n; i++)
        {
            if(pre[i]==suff[i]) return i;
        }
        return -1;
    }
}