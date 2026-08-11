import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {
   
        List<Integer> nums_list= new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            nums_list.add(nums[i]);
        }
        Collections.sort(nums_list);
         for(int i = 0; i < nums.length; i++){
            nums[i] = nums_list.get(i);
        }
       

        int longest = 1;
        int count = 1;

        for(int i=0;i<nums.length-1;i++){

            if(nums[i+1] - nums[i] == 1){
                count++;
                longest = Math.max(longest, count);
            }
            else if(nums[i+1] != nums[i]){
                count = 1;
            }

        }
 return longest;
    }
}

public class longest_consecutive_sequence{
    public static void main(String[] args) {
        Solution myobj=new Solution();
        int nums[]={100,4,200,1,3,2};
       System.out.println( myobj.longestConsecutive(nums));
        
        
    }
}