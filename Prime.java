import java.util.*;
public class Prime {
    public static void isPrime(int n)
    {
        int prime = 1;
        for(int i = 2 ; i<=Math.floor(Math.sqrt(n)); i++)
        {
            if(n%i == 0){
                prime = 0;
                break;
            }
        }
        if(prime == 1 ){
            System.out.println("Prime Number");
        }else{
            System.out.println("not prime");
        }
    }

    public static void main(String[] args) {
        System.out.println("Enter Number To Check ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        isPrime(num);
        sc.close();
    }
}
