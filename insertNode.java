//  Insert a Node After a Given Position in a Doubly Linked List

import java.util.Scanner;

public class insertNode {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Create doubly linked list
        for (int i = 0; i < N; i++) {
            int value = sc.nextInt();
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int X = sc.nextInt();
        int P = sc.nextInt();

        // Find node at index P
        Node current = head;

        for (int i = 0; i < P; i++) {
            current = current.next;
        }

        // Create new node
        Node newNode = new Node(X);

        // Insert after current node
        newNode.prev = current;
        newNode.next = current.next;

        if (current.next != null) {
            current.next.prev = newNode;
        } else {
            tail = newNode;
        }

        current.next = newNode;

        // Print from head to tail
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();

        // Print from tail to head
        temp = tail;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }

        sc.close();
    }
}
