public class RvrseLL {
    Node head;
    class Node{
        int data;
        Node next;

        Node (int data){
            this.data = data;
            this.next = null;
        }
    }
    // Insert start
    public void addFirst(int data)
    {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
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

    public static void main(String[] args) {
        RvrseLL list = new RvrseLL();

        list.addFirst(0);
        list.addFirst(2);
        list.addFirst(3);
        list.PrintList();
    }

    
}