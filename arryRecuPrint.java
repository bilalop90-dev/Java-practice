public class arryRecuPrint {
    static int PrintArray(int[] n, int count){
        if(count == n.length-1){
            return 0;
        }
        System.out.println(n[count]);        
        return PrintArray(n, count+1);
    }

    public static void main(String[] args) {
        int num[] = {3,5,7,9};
        PrintArray(num, 0);
    }
}
