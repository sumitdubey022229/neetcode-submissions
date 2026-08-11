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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int nodes = countNodes(head);
        int frombegin = nodes-n+1;
        int index = 1;
        ListNode curr =head,prev =null;
        while(curr!=null){
            if(frombegin == index){
                if(prev==null)
                    return head.next;
                else{
                    prev.next = curr.next;
                    break;
                }
            }
            prev = curr;
            curr = curr.next;
            index++;
        }

        return head;
    }

    private static int countNodes(ListNode head){
        int count=0;
        while(head!=null){
            count++;
            head = head.next;
        }
        return count;
    }
}
