class Solution {
    public int[] maxSlidingWindow(int[] arr, int k) {
        
        Deque<Integer> dq = new LinkedList<>();
        int n = arr.length;
        int [] ans = new int[n-k+1];
        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i<arr.length; i++)
        {
            // out of window condition
            while(dq.size() > 0 && dq.getFirst() <= i-k)
            {
                dq.removeFirst();
            }
            // remove smaller values
            while(dq.size() > 0 && arr[dq.getLast()] <= arr[i] )
            {
                dq.removeLast();
            }
            dq.addLast(i);
            if(i>=k-1) list.add(arr[dq.getFirst()]);
        }

        for(int i = 0; i<list.size(); i++)
        {
            ans[i] = list.get(i);
        }

        return ans;
    }
}