class Solution {
    public int findKthLargest(int[] arr, int k) {
        return quickSelect(arr, 0, arr.length - 1, k);
    }

    private int quickSelect(int[] arr, int low, int high, int k) {
        int pi = partition(arr, low, high); // pi+1th smallest element
        if (pi + 1 == k) {
            return arr[pi];
        } else if (pi + 1 < k) {
            return quickSelect(arr, pi + 1, high, k);
        } else
            return quickSelect(arr, low, pi - 1, k);
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low, j = high - 1;
        while (i <= j) {
            if (arr[i] >= pivot)
                i++;
            else if (arr[j] < pivot)
                j--;
            else {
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
