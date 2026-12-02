class Solution {
    public int[] leftRightDifference(int[] arr) {
        int n = arr.length;
        int []pre = new int[n];
        if(arr.length==1){
            arr[0] = 0;
            return arr;
        }
        pre[0] = 0;
        pre[1] = arr[0];

        // Finding Prefix sum

        for(int i = 2; i<n; i++){
            pre[i] = pre[i-1] + arr[i-1];
        }
        
        // // Finding suffix sum
        int []suff = new int[n];

        suff[n-1] = 0;
        suff[n-2] = arr[n-1];

        for(int  i = n-3; i>=0; i--)
        {
            suff[i] = suff[i+1] + arr[i+1];
        }

        int []sum = new int[n];

        for(int i = 0; i<n; i++)
        {
            sum[i] = Math.abs(pre[i] - suff[i]);
        }

        return sum;

    }
}