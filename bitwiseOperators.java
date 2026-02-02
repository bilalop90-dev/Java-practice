public class bitwiseOperators {
    public static void main(String[] args) {
        int a = 6; // 0+2+4 = 6    
        int b = 11; // 1+2+8 = 11
        System.out.println(a & b); // bitwise AND
        System.out.println(a | b); // bitwise OR
        System.out.println(a ^ b); // bitwise XOR
        System.out.println(~a);    // bitwise NOT
        System.out.println(a << 2); // left shift
        System.out.println(a >> 2); // right shift
    }
}


// Output
// 0100  
// 1111
// 1101
// 1001
// 0100
// 0011