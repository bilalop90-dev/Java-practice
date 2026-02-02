import java.util.*;
public class search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array\n");
        int size = sc.nextInt();
        int arr [] = new int[size];
        // input of Array
        for(int i = 0; i<size ;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Printing the Array\n");
        for(int i = 0; i<size ;i++)
        {
            System.out.println(arr[i]);
        }

        System.out.println("Element to search Within the Array");
        int target = sc.nextInt(); 
        int count = 0;
        for(int i = 0; i<size ;i++)
        {
            if (target == arr[i]) {
                System.out.println("Found at "+i);
                count++;
            }
        }
        if (count==0) {
            System.out.println("Not found");
        }
        sc.close();
    }
}
