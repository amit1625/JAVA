public class removeNthNodeFromEndOfList {
    ListNode head;
    int n;
    if(head.next=null){
        return;
    }
    int size=0;
    ListNode curr=head;
    while(curr!=null){
        curr=curr.next;
        size++;
    }
    int indexToSearch= size-n;
    ListNode prev=head;
    int i=0;
    while(i<indexToSearch){
        prev=prev.next;
        i++;
    }
    prev.next = prev.next.next;
    return head;
}
