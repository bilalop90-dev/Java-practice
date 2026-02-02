public class LList {
    Node head;
    public class Node{
        String data;
        Node next;

        Node(String data)
        {
            this.data = data;
            this.next = null; 
        }
    }
    // Adding an Element in node From the Start
    public void addFirst(String data)
    {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }

        newNode = head;
        head = newNode;
    }

    // Adding an Element in node From the End

    public void addLast(String data)
    {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }

        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }
    // Print LinkedList
    public void PrintList(){
        if (head == null) {
            System.out.println("Linked List is Empty");
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + "->");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    // Delete First Element in List

    public void DeleteFirstList()
    {
        if (head == null) {
            System.out.println("List is Empty");
            return;
        }
        head = head.next;
    }

    // Delete Last Element in List

    public void DeleteLastList()
    {
        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        if (head.next == null) {
            System.out.println("Single Element Present");
        }

        Node SecondLast = head;
        Node Last = head.next;

        while (Last.next != null) {
            Last=Last.next;
            SecondLast = SecondLast.next;
        }
        SecondLast.next = null;
    }

    public static void main(String[] args) {
        LList list = new LList();
        list.addFirst("Linked");
        list.addFirst("List");
        list.addLast("Manual");
        list.addFirst("Method");

        list.PrintList();
    }
}
