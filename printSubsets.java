public class printSubsets {
    static void SubsetPrint(String processed , String unprocessed)
    {
        if(unprocessed.length()==0)
        {
            System.out.println(processed);
            return ;
        }
        char ch = unprocessed.charAt(0);

        SubsetPrint(processed+ch, unprocessed.substring(1));
        SubsetPrint(processed, unprocessed.substring(1));
    }
    public static void main(String[] args) {
        SubsetPrint("", "abc"); 
    }
}
