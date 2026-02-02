import java.util.Scanner;

public class find {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        // int found = 0;
        int list[] ={11,22,33,44,55};
        for(int i = 0; i<=4 ; i++){
            if(a==list[i]){
                System.out.println("found at index "+ i); 
            }
        }
        sc.close();
    }
}
