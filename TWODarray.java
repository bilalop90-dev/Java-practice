import java.util.*;
public class TWODarray {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter the Rows of Matrix");
     int rows = sc.nextInt();
     System.out.println("Enter the columns of matrix");
     int col = sc.nextInt();
     int arr_2D[][]= new int[rows][col];
    //  Input Element
        System.out.println("Enter Elements ");
    for (int i = 0; i < rows;i++)
    {
        for(int j = 0; j < col;j++){
            arr_2D[i][j]=sc.nextInt();
        }
    }

    // Output Elements
        for (int i = 0; i < rows;i++)
    {
        for(int j = 0; j < col;j++){
            System.out.print(arr_2D[i][j] + " ");
        }
        System.out.println();
    }

    System.out.println("Element to be Searched ");
    int target = sc.nextInt();
    boolean state = false;

    // Search Element

        for (int i = 0; i < rows;i++)
    {
        for(int j = 0; j < col;j++){
            if(target == arr_2D[i][j]){
                System.out.println("indices are : " + i + " , " + j);
                state=true;
            }
        }
    }

    if (state != true) {
        System.out.println("not found");
    }


    sc.close();



    }
    
}
