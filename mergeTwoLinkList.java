    class ListNode {
        int val;
        ListNode next;
    
        ListNode(int val) {
            this.val = val;
        }
    }
    
    public class mergeTwoLinkList {
        public static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
            if (l1 == null) 
            return l2;
            if (l2 == null)
            return l1;
    
            if (l1.val < l2.val) {
                l1.next = mergeTwoLists(l1.next, l2); 
                return l1;
            } else {
                l2.next = mergeTwoLists(l1, l2.next);  
                return l2;
            }
        }
    
        public static void printList(ListNode head) {
            while (head != null) {
                System.out.print(head.val + " -> ");
                head = head.next;
            }
            System.out.println("null");
        }
        public static void main(String[] args) {
            ListNode l1 = new ListNode(2);
            l1.next = new ListNode(4);
            l1.next.next = new ListNode(8);
            l1.next.next.next = new ListNode(10);
                ListNode l2 = new ListNode(1);
            l2.next = new ListNode(3);
            l2.next.next = new ListNode(6);
            l2.next.next.next = new ListNode(6);
            l2.next.next.next.next = new ListNode(11);
            l2.next.next.next.next.next = new ListNode(14);
            ListNode merged = mergeTwoLists(l1, l2);
            printList(merged);  
        }
}
