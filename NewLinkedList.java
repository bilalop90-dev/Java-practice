public class NewLinkedList {
    Node head;
    class Node{
        String data;
        Node next;
        
        Node(String data){
            this.data = data;
            this.next = null;
        }
    }
    // Adding Element 
    void AddElement(String data)
    {
        Node addedNode = new Node(data);
        if (head==null) {
            head = addedNode;
            return;
        }
        addedNode.next = head;
        head = addedNode;
    }
    // Delete a Node
    void DeleteNode(){
        if (head == null) {
            System.out.println("The List is Empty");
            return;
        }
        head = head.next;
    }
    // Delete From Last
    void DltLastNode(){
        if (head==null) {
            System.out.println("The List is Empty");
            return;
        }
        if (head.next == null) {
            System.out.println("Single Node Present");
            head = head.next;
            return;
        }
        Node SecondLastNode = head;
        Node LastNode = head.next;
        while (LastNode.next != null) {
            LastNode = LastNode.next;
            SecondLastNode = SecondLastNode.next;
        }
        SecondLastNode.next = null;
    }
    // Printing Linked List
    void PrintLList(){
        if (head==null) {
            System.out.println("The List is Empty");
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + "->");
            currNode = currNode.next;
        }
        System.out.println("Null");
    }
    // Reverse Linked List
    void ReverseLL(Node head){
        if (head == null) {
            return;
        }
        ReverseLL(head.next);
        System.out.print(head.data + " ");
    }
    public static void main(String[] args) {
        NewLinkedList NewList = new NewLinkedList();
        
        NewList.AddElement("first");
        NewList.AddElement("Second");
        NewList.AddElement("third");
        NewList.AddElement("Fourth");
        NewList.DltLastNode();
        NewList.DeleteNode();
        NewList.ReverseLL(NewList.head);
    }
}
