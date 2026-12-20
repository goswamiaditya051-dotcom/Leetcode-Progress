class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        // int startTime = arr[0][0];
        
        Arrays.sort(arr,(a,b)->a[1]-b[1]);

        int count = 1;
        int endTime = arr[0][1];

        for(int i = 1; i<arr.length; i++)
        {
            int startTime = arr[i][0];
            if(startTime >= endTime)
            {
                count++;
                endTime = arr[i][1];
            }            
        }
        return Math.abs(count-arr.length);
    }
}