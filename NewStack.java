public class NewStack {
    Node top;
    class Node{
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }
    // Add Element
    void push(int data)
    {
        Node NewNode = new Node(data);
        if (top == null) {
            top = NewNode;
            return;
        }
        NewNode.next = top;
        top = NewNode;
    }

    // Delete an Element

    void pop(){
        if (top==null) {
            System.out.println("Stack is Underflow");
            return;
        }
        int tmp = top.data;
        top = top.next;

        System.out.println("Element that has been popped: "+tmp);
    }

    // peek or Current top

    int peek(){
        if (top == null) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return top.data;
    }

    // Printing Stack

    void PrintStack(){
        if (top == null) {
            System.out.println("Stack is Underflow");
            return;
        }
        Node currNode = top;
        while (currNode != null) {
            System.out.print(currNode.data+" ");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    public static void main(String[] args) {
        NewStack stack = new NewStack();

        stack.push(0);
        stack.push(1);
        stack.push(2);
        stack.PrintStack();

        stack.pop();
        stack.push(2);
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();

        stack.PrintStack();
        System.out.println(stack.peek());
    }
}
