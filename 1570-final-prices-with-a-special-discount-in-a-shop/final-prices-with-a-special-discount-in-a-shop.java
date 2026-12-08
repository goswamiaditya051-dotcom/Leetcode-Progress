class Solution {
    public int[] finalPrices(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        int []nse = new int[n];
        nse[n-1] = arr[n-1];
        st.push(arr[n-1]);

        for(int i = n-2; i>=0; i--)
        {
            while(st.size()>0 && arr[i] < st.peek())
            {
                st.pop();
            }
            
            nse[i] = ( st.size()==0 ) ? arr[i] : Math.abs(st.peek()-arr[i]);
            st.push(arr[i]);
        }
        return nse;
    }
}
