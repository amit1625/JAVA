import java.util.*;

import org.w3c.dom.Node;
    class LinkedList {
        Node head;
    
        static class Node {
            int data;
            Node next;
    
            Node(int data) {
                this.data = data;
                next = null;
            }
        }
    
        // Function to reverse the linked list
        public Node reverse(Node node) {
            Node prev = null;
            Node current = node;
            Node next = null;
    
            while (current != null) {
                next = current.next;  // Store next
                current.next = prev;  // Reverse current node's pointer
                prev = current;       // Move pointers one position ahead
                current = next;
            }
            return prev;
        }
    
        // Function to print the linked list
        public void printList(Node node) {
            while (node != null) {
                System.out.print(node.data + " ");
                node = node.next;
            }
        }
    
        public static void main(String[] args) {
            LinkedList list = new LinkedList();
            list.head = new Node(1);
            list.head.next = new Node(2);
            list.head.next.next = new Node(3);
            list.head.next.next.next = new Node(4);
            list.head.next.next.next.next = new Node(5);
    
            System.out.println("Original Linked List:");
            list.printList(list.head);
    
            list.head = list.reverse(list.head);
    
            System.out.println("\nReversed Linked List:");
            list.printList(list.head);
        }
    }
    