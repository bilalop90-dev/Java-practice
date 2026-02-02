import java.util.ArrayList;

public class Permutations {
    static ArrayList<String> PrintPermutation(String processed , String Unprocessed)
    {
        if(Unprocessed.length()==0)
        {
            ArrayList<String> list = new ArrayList<>();
            list.add(processed);
            return list;
        }
        char ch = Unprocessed.charAt(0);
        ArrayList<String> ans = new ArrayList<>();

        for(int i = 0;i<=processed.length();i++)
        {
            String first = processed.substring(0, i);
            String rest = processed.substring(i,processed.length());
            ans.addAll(PrintPermutation(first+ch+rest, Unprocessed.substring(1)));
        }
        return ans;
    }
    public static void main(String[] args) {
        ArrayList<String> ans = PrintPermutation("", "abc");
        System.out.println(ans);

    }
}
