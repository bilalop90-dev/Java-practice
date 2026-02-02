public class RemoveOccurence {

    static String removeA(String str) {
        if (str.length() == 0) {
            return "";
        }

        char ch = str.charAt(0);

        if (ch == 'a') {
            return removeA(str.substring(1));
        }

        return ch + removeA(str.substring(1));
    }

    public static void main(String[] args) {
        System.out.println(removeA("bananas"));
    }
}
