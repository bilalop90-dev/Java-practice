public class StackDSA {
    Stack top;
    public class Stack{
        int data;
        Stack next;

        Stack(int data)
        {
            this.data = data;
            this.next = null;
        }
    }
        // Insert 
        public void push(int data)
        {
            Stack nodeStack = new Stack(data);
            nodeStack.next = top;
            top = nodeStack;
        }

        // Delete
        public void pop(){
            if (top == null) {
                System.out.println("Stack is Empty");
            }
            top = top.next;
        }

        // Current element in Stack

        public int peek(){
            if (top == null) {
                System.out.println("Stack is empty");
                return -1;
            }
            return top.data;
        }

        // Display

        public void display(){
            if (top == null) {
                System.out.println("Stack is Empty");
            }
            Stack currStack = top;
            while (currStack!=null) {
                System.out.print(currStack.data + "->");
                currStack = currStack.next;
            }
            System.out.println("Null");
        }
    
    public static void main(String[] args) {
        StackDSA myStack = new StackDSA();

        myStack.push(23);
        myStack.push(9);
        myStack.push(8);
        myStack.pop();
        myStack.display();
        myStack.pop();
        System.out.println("Current top of Stack "+myStack.peek());



    }
}
