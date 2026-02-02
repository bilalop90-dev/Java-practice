public class countSubsets {
    static int SubsetCount(String processed, String unprocessed)
    {
        if(unprocessed.length()==0)
        {
            return 1;
        }
        char ch = unprocessed.charAt(0);
        int include = SubsetCount(ch + processed, unprocessed.substring(1));
        int exclude = SubsetCount(processed, unprocessed.substring(1));
        return include+exclude;
    }
    public static void main(String[] args) {
        System.out.println(SubsetCount("","abc"));
    }
}
