class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
     
        
        for(int a:nums){
               int c=0;
            while(a>0){
                a/=10;
                c++;
            }
            if(c%2==0){
                count++;
            }
        }
        return count;   
        
    }
}