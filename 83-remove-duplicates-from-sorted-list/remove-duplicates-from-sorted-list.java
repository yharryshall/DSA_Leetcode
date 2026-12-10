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
    public ListNode deleteDuplicates(ListNode head) {
        //It Is Single-Pointer + Lookahead (Not Two Pointers)
       //Linked list ke naam ka data banao
       ListNode temp = head;
       //traversal karna hai ll ka end tak current.next != null and isme 2 pointer hoga to compare so current.next != null
       while(temp!= null && temp.next != null){//traversal for 2 pointers 
         if(temp.val == temp.next.val){
            temp.next = temp.next.next;
         }
         else{
            temp = temp.next;
         }

       }
       return head;
    }
}