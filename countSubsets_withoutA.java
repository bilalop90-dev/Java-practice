public class countSubsets_withoutA{
    static int Exclude_a(String processed , String unprocessed)
    {
        if(unprocessed.length()==0)
        {
            System.out.println(processed);
            return 1;
        }
        char ch = unprocessed.charAt(0);
        int count = 0;
        
        if (ch != 'a') {
            count += Exclude_a(processed+ch, unprocessed.substring(1));
        }
        count += Exclude_a(processed, unprocessed.substring(1));
        return count;
    }
    public static void main(String[] args) {
        System.out.println(Exclude_a("", "abc"));
    }
}
