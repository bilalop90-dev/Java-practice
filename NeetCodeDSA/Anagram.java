// Ques . find whether a string is anagram or not 
package NeetCodeDSA;

import java.util.Arrays;

public class Anagram {
    public static boolean isAnagram(String f , String s){
        // Base Case
        if(f.length()!=s.length())
        {
            return false;
        }
        char[] chars = f.toLowerCase().toCharArray();
        char[] chars2 = s.toLowerCase().toCharArray();

        Arrays.sort(chars);
        Arrays.sort(chars2);

        return Arrays.equals(chars, chars2);
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("LISTEN", "silent"));
        System.out.println(isAnagram("jar", "jam"));
    }
}
