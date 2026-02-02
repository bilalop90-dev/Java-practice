public class sumArrRecursion {
    static int SumArr(int[]arr,int count)
    {
        if(count == arr.length)
        {
            return 0;
        }
        return arr[count] + SumArr(arr, count+1);
    }
    public static void main(String[] args) {
        int arr [] = {3,5,7,9};
        System.out.println(SumArr(arr, 0));

    }
}
