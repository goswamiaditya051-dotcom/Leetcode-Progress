/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode insertionSortList(ListNode head) {
        int count = 0;
        ListNode temp = head;
        while(temp!=null)
        {
            count++;
            temp = temp.next;
        }

        int []arr = new int[count];
        ListNode a = head;
        for(int i = 0; i<count; i++)
        {
            arr[i] = a.val;
            a = a.next;
        }

        quickSort(arr,0,arr.length-1);

        ListNode d1 = new ListNode(-1);
        ListNode c = d1;
        
        for(int i = 0; i<count; i++)
        {
            c.next = new ListNode(arr[i]);
            c = c.next;
        }
        return d1.next;

    }
    public void quickSort(int[]arr,int low,int high){
        if(low>=high) return;
        int p = partition(arr,low,high);
        quickSort(arr,low,p-1);
        quickSort(arr,p+1,high);
    }
    public int partition(int[]arr,int low,int high){
        int n = arr.length;
        int pivot = arr[high];
        int i = low;
        int j = high-1;
        while(i<=j){
            if(arr[i]<=pivot) i++;
            else if(arr[j]>pivot) j--;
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