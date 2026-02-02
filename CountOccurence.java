public class CountOccurence {
    static int countA(String str){
        if(str.length()==0){
            return 0;
        }
        else if(str.charAt(0)=='a'){
            return 1 + countA(str.substring(1));
        }

        return 0 + countA(str.substring(1));
    }
    public static void main(String[] args) {
        String mystr = "Bananas";
        System.out.println(countA(mystr));
    }
}
