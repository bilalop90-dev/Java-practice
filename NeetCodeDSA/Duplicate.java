// Ques. Find if there is a duplicate 
package NeetCodeDSA;
import java.util.Arrays;
public class Duplicate {
   public static boolean isDuplicate(int[] nums){
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5};
        Arrays.sort(nums);
        System.out.println(isDuplicate(nums));
    }
}
