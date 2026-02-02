public class withoutA{
    static void Exclude_a(String processed , String unprocessed)
    {
        if(unprocessed.length()==0)
        {
            System.out.println(processed);
            return ;
        }
        char ch = unprocessed.charAt(0);

        if (ch != 'a') {
            Exclude_a(ch+processed, unprocessed.substring(1));
        }
            Exclude_a(processed, unprocessed.substring(1));
    }
    public static void main(String[] args) {
        Exclude_a("", "abc");
    }
}
