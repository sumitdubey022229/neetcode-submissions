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
    public ListNode reverseKGroup(ListNode head, int k) {
        // reverse part and append
        ListNode result = new ListNode();
        ListNode curr = head,future_head=head,prev=null, returnList=result;
        int count=0;

        while(curr!=null){
            //revrerse upto - k
            ListNode temp = curr.next;
            curr.next = prev;
            if(count==0){
                future_head = curr;
            }
            prev = curr;
            curr = temp;
            count++;

            //append in resul, maintain the pointer of lastnode as future tail
            if(count==k){
                count = 0;
                result.next = prev;
                prev = null;
                result = future_head;
            }
        }

        if(count>0){
            //reverse them back...
            prev = reverseLinkedList(prev);
            result.next = prev;
        }

        return returnList.next;
    }

    public ListNode reverseLinkedList(ListNode list){
        ListNode prev = null;
        while(list!=null){
            ListNode temp = list.next;
            list.next = prev;
            prev = list;
            list = temp;
        }
        list = prev;
        return prev;
    }
}
