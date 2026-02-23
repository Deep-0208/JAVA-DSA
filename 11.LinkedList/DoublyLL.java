public class DoublyLL {

    // Node definition
    private class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    // Add element at the beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    // Add element at the end
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    // Remove first element
    public void removeFirst() {
        if (head == null) {
            return;
        }

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
    }

    // Remove last element
    public void removeLast() {
        if (head == null) {
            return;
        }

        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }

    // Reverse the doubly linked list
    public void reverse() {
        Node curr = head;
        Node prev = null;

        // Old head becomes new tail
        tail = head;

        while (curr != null) {
            Node next = curr.next;

            curr.next = prev;
            curr.prev = next;

            prev = curr;
            curr = next;
        }
        head = prev;
    }

    // Print list forward
    public void printForward() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ⇄ ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Print list backward (interview bonus)
    public void printBackward() {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " ⇄ ");
            temp = temp.prev;
        }
        System.out.println("null");
    }

    public int size() {
        return size;
    }

    // Driver code
    public static void main(String[] args) {
        DoublyLL dll = new DoublyLL();

        dll.addLast(2);
        dll.addLast(3);
        dll.addLast(4);
        dll.addFirst(1);

        dll.printForward();    // 1 ⇄ 2 ⇄ 3 ⇄ 4 ⇄ null

        dll.reverse();
        dll.printForward();    // 4 ⇄ 3 ⇄ 2 ⇄ 1 ⇄ null

        dll.removeFirst();
        dll.printForward();    // 3 ⇄ 2 ⇄ 1 ⇄ null

        dll.removeLast();
        dll.printForward();    // 3 ⇄ 2 ⇄ null
    }
}
