public class ASCIISubset {
    static int ASCIISubsetPrint(String processed , String unprocessed)
    {
        if(unprocessed.length()==0)
        {
            System.out.println(processed);
            return 1;
        }
        char ch = unprocessed.charAt(0);
        int ascii = unprocessed.charAt(0);
        int count = 0;

        count +=ASCIISubsetPrint(processed+ch, unprocessed.substring(1));
        count +=ASCIISubsetPrint(processed + ascii , unprocessed.substring(1));
        count +=ASCIISubsetPrint(processed, unprocessed.substring(1));

        return count;
    }
    public static void main(String[] args) {
        ASCIISubsetPrint("", "bc"); 
        int CountSubsets =ASCIISubsetPrint("", "bc"); 
        System.out.println(CountSubsets);
    }
}
