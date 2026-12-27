package com.sid.leetcode.medium;

/** LeetCode 86 - Partition List. Maintains stable lower-than-x and greater/equal lists. */
public class PartitionList_86 {
    public ListNode partition(ListNode head,int x) {
        ListNode lessDummy=new ListNode(0),greaterDummy=new ListNode(0);
        ListNode less=lessDummy,greater=greaterDummy;
        while(head!=null){
            ListNode next=head.next;
            head.next=null;
            if(head.val<x){less.next=head;less=head;}else{greater.next=head;greater=head;}
            head=next;
        }
        less.next=greaterDummy.next;
        return lessDummy.next;
    }
    public static class ListNode {
        public int val;public ListNode next;
        public ListNode(){}public ListNode(int val){this.val=val;}
        public ListNode(int val,ListNode next){this.val=val;this.next=next;}
    }
    public static void main(String[] args) {
        ListNode h=new ListNode(1,new ListNode(4,new ListNode(3,new ListNode(2,new ListNode(5,new ListNode(2))))));
        ListNode r=new PartitionList_86().partition(h,3);
        while(r!=null){System.out.print(r.val+" ");r=r.next;}
    }
}
