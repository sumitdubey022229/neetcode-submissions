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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode merged =new ListNode();ListNode head=null;
        boolean first=true;
        while(list1!=null&&list2!=null){
            int val;
            if(list1.val<=list2.val){
                val =list1.val;
                list1 = list1.next;
            }else{
                val =list2.val;
                list2 = list2.next;
            }
            if(first){
                first = false;
                merged.val = val;
                head = merged;
            }else{
                merged.next = new ListNode(val);
                merged = merged.next;
            }
        }

        while(list1!=null){
            if(first){
                first = false;
                merged.val =list1.val;
                head = merged;
            }else{
                merged.next = new ListNode(list1.val);
                merged = merged.next;

            }
            list1 = list1.next;
        }
        while(list2!=null){
            if(first){
                first = false;
                merged.val = list2.val;
                head = merged;
            }else{
                merged.next = new ListNode(list2.val);
                merged = merged.next;
            }
            list2 = list2.next;
        }
        return  head;
    }
}