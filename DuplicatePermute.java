import java.util.Arrays;

public class DuplicatePermute {

    static int permute(String processed, String unprocessed) {

        // Base case
        if (unprocessed.length() == 0) {
            System.out.println(processed);
            return 1;
        }

        int count = 0;

        for (int i = 0; i < unprocessed.length(); i++) {

            // 🔑 Skip duplicate characters at same level
            if (i > 0 && unprocessed.charAt(i) == unprocessed.charAt(i - 1)) {
                continue;
            }

            char ch = unprocessed.charAt(i);

            String rest =
                    unprocessed.substring(0, i) +
                    unprocessed.substring(i + 1);

            count += permute(processed + ch, rest);
        }

        return count;
    }

    public static void main(String[] args) {

        String input = "aab";

        // Step 1: Sort
        char[] arr = input.toCharArray();
        Arrays.sort(arr);
        String sorted = new String(arr);

        int total = permute("", sorted);
        System.out.println("Total permutations: " + total);
    }
}
