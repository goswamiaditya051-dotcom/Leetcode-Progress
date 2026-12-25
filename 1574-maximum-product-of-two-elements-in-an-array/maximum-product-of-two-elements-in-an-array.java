class Solution {
    public int maxProduct(int[] arr) {
        int n = arr.length;
        if(n==2) return ( arr[n-1] - 1 )*( arr[n-2] - 1 ); 
        
        int a = quickSort(arr,0,n-1,n-1);
        int b = quickSort(arr,0,n-1,n-2);

        return (a-1) * (b-1);

    }
    public int quickSort(int[]arr,int low,int high,int k){
        if(low==high) return arr[low];
        int p = partition(arr,low,high,k);
        if(p>k)
        {
            return quickSort(arr,low,p-1,k);
        }
        else if(p<k)
        {
            return quickSort(arr,p+1,high,k);
        }
        else{
            return arr[p];
        }
        
    }
    public int partition(int[]arr,int low,int high,int k){
        int pivot = arr[high];
        int i = low;
        int j = high-1;

        while(i<=j)
        {
            if(arr[i]<=pivot)
            {
                i++;
            }
            else if(arr[j] > pivot )
            {
                j--;
            }
            else{
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
        int temp = arr[i];
        arr[i] = arr[high];
        arr[high] = temp;
        return i;
    }
}