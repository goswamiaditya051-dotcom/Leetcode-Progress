import java.util.Random;

class Solution {
    private final Random rand = new Random();

    public int[] sortArray(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
        return arr;
    }

    public void quickSort(int[] arr, int low, int high) {
        if (low >= high) return;

        // 1. Pick a random pivot and move it to the start (low)
        int randIdx = low + rand.nextInt(high - low + 1);
        swap(arr, low, randIdx);
        int pivot = arr[low];

        // 2. 3-way partition (Dutch National Flag)
        // [low ... lt - 1] < pivot
        // [lt ... gt]     == pivot
        // [gt + 1 ... high] > pivot
        int lt = low;
        int i = low + 1;
        int gt = high;

        while (i <= gt) {
            if (arr[i] < pivot) {
                swap(arr, lt++, i++);
            } else if (arr[i] > pivot) {
                swap(arr, i, gt--);
            } else {
                i++;
            }
        }

        // 3. Recursively sort only the strictly < and strictly > parts
        quickSort(arr, low, lt - 1);
        quickSort(arr, gt + 1, high);
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
