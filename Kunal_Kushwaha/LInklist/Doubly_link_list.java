public class Doubly_link_list {
    public static void main(String[] args) {
        DLL list = new DLL();
        list.insertFirst(5);
        list.insertFirst(4);
        list.insertFirst(3);
        list.insertFirst(2);

        list.insertLast(7);

        list.display();

        list.inserMiddle(7, 10);

        list.display();
        list.displayReverse();

    }

}

class DLL {
    private Node head;
    private Node tail;
    private int size;

    public DLL() {
        this.size = 0;
    }

    /*************************************** */
    // Insertion
    public void insertFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        node.prev = null;
        if (head != null) {
            head.prev = node;
        } else {
            tail = node;
        }
        head = node;
        size++;
    }

    public void insertLast(int value) {
        if (head == null) {
            insertFirst(value);
            return;
        }
        Node node = new Node(value);
        node.prev = tail;
        tail.next = node;
        node.next = null;
        tail = node;
        size++;
    }

    public void inserMiddle(int after, int value) {
        Node node = new Node(value);
        Node temp = head;
        while (temp != null) {
            if (temp.value == after) {
                node.next = temp.next;
                temp.next = node;
                node.prev = temp;
                if (node.next != null) {
                    node.next.prev = node;
                } else {
                    tail = node;
                }
                size++;
                return;
            }
            temp = temp.next;
        }
        return;

    }

    /**************************************** */
    // Display
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.println("End");
    }

    public void displayReverse() {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.value + "->");
            temp = temp.prev;
        }
        System.out.println("Start");
    }

    private class Node {
        private int value;
        private Node next;
        private Node prev;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next, Node prev) {
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }
}
