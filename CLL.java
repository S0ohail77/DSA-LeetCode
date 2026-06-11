public class CLL {

    // Node class representing each element in the circular linked list
    static class Node {
        int data;
        Node next;
    }

    // ===================== INSERTION OPERATIONS =====================

    // 1. Add to empty list
    static Node addToEmpty(Node last, int data) {
        if (last != null)
            return last;

        Node newNode = new Node();
        newNode.data = data;
        last = newNode;
        newNode.next = last; // Point to itself (circular link)
        return last;
    }

    // 2. Add node at front
    static Node addFront(Node last, int data) {
        if (last == null)
            return addToEmpty(last, data);

        Node newNode = new Node();
        newNode.data = data;
        newNode.next = last.next;
        last.next = newNode;
        return last;
    }

    // 3. Add node at end
    static Node addEnd(Node last, int data) {
        if (last == null)
            return addToEmpty(last, data);

        Node newNode = new Node();
        newNode.data = data;
        newNode.next = last.next;
        last.next = newNode;
        last = newNode; // Update last
        return last;
    }

    // 4. Add node after a given item
    static Node addAfter(Node last, int data, int item) {
        if (last == null)
            return null;

        Node p = last.next;
        do {
            if (p.data == item) {
                Node newNode = new Node();
                newNode.data = data;
                newNode.next = p.next;
                p.next = newNode;

                if (p == last)
                    last = newNode; // Update last if inserted after the last node

                return last;
            }
            p = p.next;
        } while (p != last.next);

        System.out.println(item + " not present in the list.");
        return last;
    }

    // ===================== DELETION OPERATION =====================

    static Node deleteNode(Node last, int key) {
        if (last == null)
            return null;

        // Case 1: Only one node
        if (last.data == key && last.next == last) {
            last = null;
            return last;
        }

        Node temp = last;

        // Case 2: Key is in the last node
        if (last.data == key) {
            while (temp.next != last)
                temp = temp.next;
            temp.next = last.next;
            last = temp;
            return last;
        }

        // Case 3: Key is somewhere else in the list
        while (temp.next != last && temp.next.data != key)
            temp = temp.next;

        // Node found
        if (temp.next.data == key)
            temp.next = temp.next.next;

        return last;
    }

    // ===================== TRAVERSAL =====================

    static void traverse(Node last) {
        if (last == null) {
            System.out.println("List is empty.");
            return;
        }

        Node p = last.next;
        do {
            System.out.print(p.data + " ");
            p = p.next;
        } while (p != last.next);
        System.out.println();
    }

    // ===================== MAIN METHOD =====================

    public static void main(String[] args) {
        Node last = null;

        // Creating a circular linked list
        last = addToEmpty(last, 6);
        last = addEnd(last, 8);
        last = addFront(last, 2);
        last = addAfter(last, 10, 2);

        System.out.print("Circular Linked List: ");
        traverse(last);

        // Deletion example
        last = deleteNode(last, 8);
        System.out.print("After Deletion: ");
        traverse(last);
    }
}
