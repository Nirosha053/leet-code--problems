class Solution {
    public boolean isPalindrome(String s) {
        s=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        char [] a= s.toCharArray();
        char[] b=a;
        char[] c=new char[a.length];
        int j=0;
        for(int i=a.length-1;i>=0;i--){
            c[j]=a[i];
            j++;
        }
        if(Arrays.equals(c,b)){ return true;}
        return false;
    }
}