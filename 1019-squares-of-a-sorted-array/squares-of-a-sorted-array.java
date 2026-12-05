class Solution {
    public int[] sortedSquares(int[] arr) {
        int n = arr.length;
        int i = 0;
        int j = n-1;
        int k = n-1;

        int[]res = new int[n];
        while(i<=j){
            int a = arr[i] * arr[i];
            int b = arr[j] * arr[j];
            if(a < b )
            {
                res[k] = b;
                j--;
            }
            else{
                res[k] = a;
                i++;
            }
            k--;
        }
        return res;
    }
}