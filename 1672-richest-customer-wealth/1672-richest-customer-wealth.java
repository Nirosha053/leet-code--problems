class Solution {
    public int maximumWealth(int[][] accounts) {
        int m=0;
        for(int a[]:accounts){
            int sum=0;
            for(int b:a){
              sum+=b;
            }
            m=Math.max(m,sum);
        }
        return m;
    }
}