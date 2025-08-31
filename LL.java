class LL {
    Node head;
    private int size;// for size
    LL(){
        this.size =0;
    }

    class Node{
        String Node;
        Node next;

        Node(String data){
            this.Node = data;
            this.next = null;
            size++;
        }
    }

    // add - first
    public void addFirst(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // add -last
    public void addLast(String data){
        Node newNode = new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node currNode= head;
        while(currNode.next!=null){
            currNode=currNode.next;
        }
        currNode.next=newNode;
    }

    // print 
    public void printList(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        Node currNode=head;
        while(currNode != null){
            System.out.print(currNode.Node + " -> ");
            currNode =currNode.next;
        }
        System.out.println("NULL");
    }

    // delete first
    public void deleteFirst(){
        if(head==null){
            System.out.println("the list is empty");
            return;
        }
        size--;
        head=head.next;
    }

    // delete last
    public void deleteLast(){
        if(head==null){
            System.out.println("the list is empty");
            return;
        }
        size--;

        if(head.next==null){
            head=null;
            return;
        }
        Node secondLast=head;
        Node lastNode=head.next;
        while(lastNode.next != null){
            lastNode=lastNode.next;
            secondLast= secondLast.next;
        }
        secondLast.next=null;
    }
    public int getSize(){
        return size;
    }
    public static void main(String[] args) {
        LL list=new LL();
        list.addFirst("a");
        list.addFirst("is"); 
        list.printList();

        list.addLast("list");
        list.printList();

        list.addFirst("This");
        list.printList();

        list.deleteFirst();
        list.printList();

        list.deleteLast();
        list.printList();

        list.addFirst("this");
        list.printList();
        System.out.println(list.getSize());

        
    }
    
}
            //new code 
            // Node class
// class Node {
//     int data;       // Data part
//     Node next;      // Pointer to the next node

//     public Node(int data) {
//         this.data = data;
//         this.next = null;
//     }
// }

// // Singly Linked List class
// class SinglyLinkedList {
//     private Node head; // Head of the linked list

//     // Constructor
//     public SinglyLinkedList() {
//         this.head = null;
//     }

//     // Insert at the beginning
//     public void insertAtBeginning(int data) {
//         Node newNode = new Node(data);
//         newNode.next = head;
//         head = newNode;
//     }

//     // Insert at the end
//     public void insertAtEnd(int data) {
//         Node newNode = new Node(data);
//         if (head == null) {
//             head = newNode;
//             return;
//         }
//         Node current = head;
//         while (current.next != null) {
//             current = current.next;
//         }
//         current.next = newNode;
//     }

//     // Insert at a specific position
//     public void insertAtPosition(int data, int position) {
//         if (position < 0) {
//             System.out.println("Invalid position!");
//             return;
//         }

//         Node newNode = new Node(data);

//         if (position == 0) {
//             newNode.next = head;
//             head = newNode;
//             return;
//         }

//         Node current = head;
//         for (int i = 0; i < position - 1; i++) {
//             if (current == null) {
//                 System.out.println("Position out of bounds!");
//                 return;
//             }
//             current = current.next;
//         }

//         newNode.next = current.next;
//         current.next = newNode;
//     }

//     // Delete a node by value
//     public void deleteByValue(int value) {
//         if (head == null) {
//             System.out.println("List is empty!");
//             return;
//         }

//         if (head.data == value) {
//             head = head.next; // Remove the head
//             return;
//         }

//         Node current = head;
//         while (current.next != null && current.next.data != value) {
//             current = current.next;
//         }

//         if (current.next == null) {
//             System.out.println("Value not found!");
//         } else {
//             current.next = current.next.next;
//         }
//     }

//     // Display the linked list
//     public void display() {
//         if (head == null) {
//             System.out.println("List is empty!");
//             return;
//         }
//         Node current = head;
//         while (current != null) {
//             System.out.print(current.data + " -> ");
//             current = current.next;
//         }
//         System.out.println("null");
//     }
// }

// // Main class to test the Singly Linked List
// public class Main {
//     public static void main(String[] args) {
//         SinglyLinkedList list = new SinglyLinkedList();

//         // Insert elements
//         list.insertAtBeginning(10);
//         list.insertAtBeginning(20);
//         list.insertAtEnd(30);
//         list.insertAtPosition(25, 2);

//         System.out.println("Linked List after insertions:");
//         list.display();

//         // Delete an element
//         list.deleteByValue(20);
//         System.out.println("Linked List after deleting 20:");
//         list.display();

//         list.deleteByValue(40); // Trying to delete a non-existing element
//     }
// }

                // double ll
                // Node class
// class DoublyNode {
//     int data;          // Data part
//     DoublyNode next;   // Pointer to the next node
//     DoublyNode prev;   // Pointer to the previous node

//     public DoublyNode(int data) {
//         this.data = data;
//         this.next = null;
//         this.prev = null;
//     }
// }

// // Doubly Linked List class
// class DoublyLinkedList {
//     private DoublyNode head; // Head of the linked list
//     private DoublyNode tail; // Tail of the linked list
        
//     // Constructor
//     public DoublyLinkedList() {
//         this.head = null;
//         this.tail = null;
//     }

//     // Insert at the beginning
//     public void insertAtBeginning(int data) {
//         DoublyNode newNode = new DoublyNode(data);
//         if (head == null) {
//             head = tail = newNode;
//         } else {
//             newNode.next = head;
//             head.prev = newNode;
//             head = newNode;
//         }
//     }
                           
//     // Insert at the end
//     public void insertAtEnd(int data) {           
//         DoublyNode newNode = new DoublyNode(data);    
//         if (tail == null) {       
//             head = tail = newNode;   
//         } else {   
//             tail.next = newNode;
//             newNode.prev = tail;
//             tail = newNode;
//         }
//     }

//     // Insert at a specific position
//     public void insertAtPosition(int data, int position) {
//         if (position < 0) {
//             System.out.println("Invalid position!");
//             return;
//         }

//         DoublyNode newNode = new DoublyNode(data);
//         if (position == 0) {
//             insertAtBeginning(data);
//             return;
//         }

//         DoublyNode current = head;
//         for (int i = 0; i < position - 1; i++) {
//             if (current == null) {
//                 System.out.println("Position out of bounds!");
//                 return;
//             }
//             current = current.next;
//         }

//         if (current == tail) {
//             insertAtEnd(data);
//         } else {
//             newNode.next = current.next;
//             newNode.prev = current;
//             current.next.prev = newNode;
//             current.next = newNode;
//         }
//     }

//     // Delete a node by value
//     public void deleteByValue(int value) {
//         if (head == null) {
//             System.out.println("List is empty!");
//             return;
//         }

//         // If the value is in the head
//         if (head.data == value) {
//             head = head.next;
//             if (head != null) {
//                 head.prev = null;
//             } else {
//                 tail = null; // List became empty
//             }
//             return;
//         }

//         // Traverse the list to find the value
//         DoublyNode current = head;
//         while (current != null && current.data != value) {
//             current = current.next;
//         }

//         if (current == null) {
//             System.out.println("Value not found!");
//         } else if (current == tail) { // If the value is in the tail
//             tail = tail.prev;
//             tail.next = null;
//         } else {
//             current.prev.next = current.next;
//             current.next.prev = current.prev;
//         }
//     }

//     // Traverse forward
//     public void traverseForward() {
//         if (head == null) {
//             System.out.println("List is empty!");
//             return;
//         }

//         DoublyNode current = head;
//         while (current != null) {
//             System.out.print(current.data + " -> ");
//             current = current.next;
//         }
//         System.out.println("null");
//     }

//     // Traverse backward
//     public void traverseBackward() {
//         if (tail == null) {
//             System.out.println("List is empty!");
//             return;
//         }

//         DoublyNode current = tail;
//         while (current != null) {
//             System.out.print(current.data + " -> ");
//             current = current.prev;
//         }
//         System.out.println("null");
//     }
// }

// // Main class to test the Doubly Linked List
// public class Main {
//     public static void main(String[] args) {
//         DoublyLinkedList list = new DoublyLinkedList();

//         // Insert elements
//         list.insertAtBeginning(10);
//         list.insertAtEnd(20);
//         list.insertAtPosition(15, 1); // Insert 15 at position 1

//         System.out.println("Traverse forward:");
//         list.traverseForward();

//         System.out.println("Traverse backward:");
//         list.traverseBackward();

//         // Delete an element
//         list.deleteByValue(15);
//         System.out.println("List after deleting 15:");
//         list.traverseForward();

//         list.deleteByValue(50); // Trying to delete a non-existing element
//     }
// }

                // circular ll
                // Node class
// class CircularNode {
//     int data;                 // Data part
//     CircularNode next;        // Pointer to the next node

//     public CircularNode(int data) {
//         this.data = data;
//         this.next = null;
//     }
// }

// // Circular Linked List class
// class CircularLinkedList {
//     private CircularNode head; // Head of the circular linked list
//     private CircularNode tail; // Tail of the circular linked list

//     // Constructor
//     public CircularLinkedList() {
//         this.head = null;
//         this.tail = null;
//     }

//     // Insert at the end
//     public void insertAtEnd(int data) {
//         CircularNode newNode = new CircularNode(data);
//         if (head == null) {
//             head = newNode;
//             tail = newNode;
//             tail.next = head; // Link tail to head
//         } else {
//             tail.next = newNode;
//             tail = newNode;
//             tail.next = head; // Maintain the circular link
//         }
//     }

//     // Insert at the beginning
//     public void insertAtBeginning(int data) {
//         CircularNode newNode = new CircularNode(data);
//         if (head == null) {
//             head = newNode;
//             tail = newNode;
//             tail.next = head; // Link tail to head
//         } else {
//             newNode.next = head;
//             head = newNode;
//             tail.next = head; // Update tail's next to the new head
//         }
//     }

//     // Delete a node by value
//     public void deleteByValue(int value) {
//         if (head == null) {
//             System.out.println("List is empty!");
//             return;
//         }

//         // Handle deletion of the head node
//         if (head.data == value) {
//             if (head == tail) { // Single node case
//                 head = null;
//                 tail = null;
//             } else {
//                 head = head.next;
//                 tail.next = head; // Maintain the circular link
//             }
//             return;
//         }

//         // Traverse the list to find the node to delete
//         CircularNode current = head;
//         do {
//             if (current.next.data == value) {
//                 current.next = current.next.next;
//                 if (current.next == head) { // Update tail if last node is deleted
//                     tail = current;
//                 }
//                 return;
//             }
//             current = current.next;
//         } while (current != head);

//         System.out.println("Value not found!");
//     }

//     // Traverse and display the circular linked list
//     public void display() {
//         if (head == null) {
//             System.out.println("List is empty!");
//             return;
//         }

//         CircularNode current = head;
//         do {
//             System.out.print(current.data + " -> ");
//             current = current.next;
//         } while (current != head);
//         System.out.println("(head)");
//     }
// }

// // Main class to test the Circular Linked List
// public class Main {
//     public static void main(String[] args) {
//         CircularLinkedList list = new CircularLinkedList();

//         // Insert elements
//         list.insertAtEnd(10);
//         list.insertAtEnd(20);
//         list.insertAtBeginning(5);

//         System.out.println("Circular Linked List:");
//         list.display();

//         // Delete an element
//         list.deleteByValue(10);
//         System.out.println("After deleting 10:");
//         list.display();

//         list.deleteByValue(50); // Trying to delete a non-existing element
//     }
// }
