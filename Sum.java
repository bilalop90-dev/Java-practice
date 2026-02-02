public class Sum {
    static void ArrSum(int[] arr) 
    {
        int total = 0;
        for(int i = 0;i<=arr.length-1;i++)
        {
            total += arr[i];
        }

        System.out.println(total);

    }

    public static void main(String[] args) {
        int arr[]= {3,5,7,9};
        ArrSum(arr);
    }
}
