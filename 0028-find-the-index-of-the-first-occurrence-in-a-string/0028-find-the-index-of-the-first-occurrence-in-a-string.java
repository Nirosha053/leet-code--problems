class Solution {
    public int strStr(String m1, String n1) {
        int m=m1.length();
        int n=n1.length();
        if(m<n) return -1;
         for(int i=0;i<=m-n;i++){
            int j=0;
            while(j<n&&m1.charAt(i+j)==n1.charAt(j)){
                j++;
            }
            if(j==n) {return i;}
         }
         return-1;
    }
}