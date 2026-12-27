package com.sid.leetcode.medium;

/** LeetCode 92 - Reverse Linked List II. Reverses the requested 1-based segment in-place. */
public class ReverseLinkedListII_92 {
    public ListNode reverseBetween(ListNode head,int left,int right) {
        if(head==null||left==right)return head;
        if(left<1||right<left)throw new IllegalArgumentException("Invalid positions");
        ListNode dummy=new ListNode(0,head),before=dummy;
        for(int i=1;i<left;i++){
            if(before.next==null)throw new IllegalArgumentException("left exceeds list length");
            before=before.next;
        }
        ListNode current=before.next;
        if(current==null)throw new IllegalArgumentException("left exceeds list length");
        for(int i=0;i<right-left;i++){
            if(current.next==null)throw new IllegalArgumentException("right exceeds list length");
            ListNode moving=current.next;
            current.next=moving.next;
            moving.next=before.next;
            before.next=moving;
        }
        return dummy.next;
    }
    public static class ListNode {
        public int val;public ListNode next;
        public ListNode(){}public ListNode(int val){this.val=val;}
        public ListNode(int val,ListNode next){this.val=val;this.next=next;}
    }
    public static void main(String[] args) {
        ListNode h=new ListNode(1,new ListNode(2,new ListNode(3,new ListNode(4,new ListNode(5)))));
        ListNode r=new ReverseLinkedListII_92().reverseBetween(h,2,4);
        while(r!=null){System.out.print(r.val+" ");r=r.next;}
    }
}
