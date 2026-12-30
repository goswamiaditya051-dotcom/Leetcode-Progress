class Solution {
    public int findKthLargest(int[] arr, int k) {
        int n = arr.length;
       return quickSort(arr,0,n-1,k);
    }
    public int quickSort(int[]arr,int low,int high,int k){
        if(low==high) return arr[low];
        int p = partition(arr,low,high);
        int Index = arr.length-k;
        if(p<Index)
        {
           return quickSort(arr,p+1,high,k);
        }
        else if(p>Index){
            return quickSort(arr,low,p-1,k);
        }
        else{
            return arr[p];
        }
    }
    public int partition(int[]arr,int low,int high){
        int pivot = arr[high];
        int i = low;
        int j = high-1;
        while(i<=j){
            if(arr[i]<=pivot)
            {
                i++;
            }
            else if(arr[j] > pivot){
                j--;
            }
            else{
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i];
        arr[i] = arr[high];
        arr[high] = temp;
        return i;
    }
}