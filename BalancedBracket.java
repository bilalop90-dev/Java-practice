public class BalancedBracket {
    Node top;
    class Node{
        char data;
        Node next;

        Node(char data)
        {
            this.data = data;
            this.next = null;
        }
    }
    // Push
    void push(char data){
        Node newNode = new Node(data);
        if (top == null) {
            top = newNode;
            return;
        }
        newNode.next = top;
        top = newNode;
    }
    // pop
    char pop(){
        if (top == null) {
            System.out.println("Stack is Underflow");
            return 0;
        }
        char tmp = top.data;
        top = top.next;
        return tmp;
    }
    
    // peek
    char peek(){
        if (top == null) {
            System.out.println("Stack is Empty");
            return 0;
        }
        return top.data;
    }

    // Print Stack
    void PrintStack(){
        if (top == null) {
            System.out.println("Stack is Empty");
            return;
        }
        Node currNode = top;
        while(currNode!=null){
            System.out.print(currNode.data + "->");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        BalancedBracket stack = new BalancedBracket();
        System.out.println(isBalanced("({[]})")); 
        System.out.println(isBalanced("()"));
        
        stack.peek();
    }

    // isBalanced
    public static boolean isBalanced(String data){
        BalancedBracket stack = new BalancedBracket();
        for(int i = 0; i < data.length(); i++){
            char ch = data.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }else{
                if (stack.top == null) {
                    return false;
                }
                char top = stack.pop();
                if (
                    (ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')
                ) {
                    return false;
                }
            }
        }
        return stack.top==null;
    }
}
