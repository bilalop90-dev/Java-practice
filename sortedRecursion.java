public class sortedRecursion {
    public static boolean ArraySort(int [] arr,int count){
        if (count==arr.length-1) {
            return true;
         }else if(arr[count]>arr[count + 1]){
             return false;
         }
        return ArraySort(arr, count+1);
    }

    public static void main(String[] args) {
        int arr [] = {1,3,9,7,8,9,4,5,6,7,8,2,0};
        System.out.println(ArraySort(arr, 0));
    }
}
