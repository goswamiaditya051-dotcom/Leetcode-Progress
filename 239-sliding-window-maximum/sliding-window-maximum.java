class Solution {
     public int[] maxSlidingWindow(int[] arr, int k) {
        int n = arr.length;
        int[]ans = new int[n-k+1];
        int idx = 0;
        Deque<Integer> dq = new LinkedList<>();
        for(int i = 0; i<arr.length; i++)
        {
            while( dq.size() > 0 && dq.getFirst()<=i-k) // out of window condition
            {
                dq.removeFirst();
            }
            while( dq.size() > 0 && arr[dq.getLast()] <= arr[i]) // Removing smaller values
            {
                dq.removeLast();
            }
            dq.addLast(i);
            if(i>=k-1){
                ans[idx] = (arr[dq.getFirst()]);
                idx++;
            }
        }
        return ans;
    }
}