class Solution {
    public int maxProduct(int[] arr) {
        int n = arr.length;
        for(int i = 0; i<n; i++)
        {
            arr[i] = arr[i]-1;
        }
        Arrays.sort(arr);
        return arr[n-1] * arr[n-2];
    }
}