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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists==null||lists.length==0){
            return null;
        }
        if(lists.length==1){
            return lists[0];
        }
        for(int i=1;i<lists.length;i++){
            lists[i] = mergeLists(lists[i-1],lists[i]);
            // printlist(lists[i]);
        }

        return lists[lists.length-1];
    }

    public ListNode mergeLists(ListNode l1,ListNode l2){

        ListNode merged = new  ListNode();
        ListNode curr = merged;

        while(l1!=null || l2!=null){
            if(l1 !=null && l2!=null){
                if(l1.val<=l2.val){
                    curr.next = new ListNode(l1.val);
                    l1 = l1.next;
                }else{
                    curr.next =new ListNode(l2.val);
                    l2 = l2.next;
                }
            }else if(l1 !=null){
                curr.next = new ListNode(l1.val);
                l1 = l1.next;
            }else if(l2!=null){
                curr.next = new ListNode(l2.val);
                l2 = l2.next;
            }
            curr = curr.next;
        }
        return merged.next;
    }

    public void printlist(ListNode head){

        while(head!=null){
            System.out.print(head.val + " ->");
            head = head.next;
        }
        System.out.print("null");

    }
}
