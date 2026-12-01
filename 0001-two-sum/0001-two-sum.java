import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
     int i=0,j=nums.length-1;
     while(i<j){
        if((nums[i]+nums[j])==target){
            return new int[]{i,j};
        }
       j--;
       if(i==j){
        i++;
        j=nums.length-1;
       }
     }
       return new int [] {};
    }
}
        

