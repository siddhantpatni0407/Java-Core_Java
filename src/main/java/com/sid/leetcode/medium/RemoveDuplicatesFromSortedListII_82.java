package com.sid.leetcode.medium;

/** LeetCode 82 - Remove Duplicates from Sorted List II. Removes every value that repeats. */
public class RemoveDuplicatesFromSortedListII_82 {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy=new ListNode(0,head),previous=dummy;
        while(head!=null){
            if(head.next!=null&&head.val==head.next.val){
                int duplicate=head.val;
                while(head!=null&&head.val==duplicate)head=head.next;
                previous.next=head;
            }else{
                previous=head;
                head=head.next;
            }
        }
        return dummy.next;
    }
    public static class ListNode {
        public int val;public ListNode next;
        public ListNode(){} public ListNode(int val){this.val=val;}
        public ListNode(int val,ListNode next){this.val=val;this.next=next;}
    }
    public static void main(String[] args) {
        ListNode h=new ListNode(1,new ListNode(2,new ListNode(3,new ListNode(3,new ListNode(4,new ListNode(4,new ListNode(5)))))));
        ListNode r=new RemoveDuplicatesFromSortedListII_82().deleteDuplicates(h);
        while(r!=null){System.out.print(r.val+" ");r=r.next;}
    }
}
