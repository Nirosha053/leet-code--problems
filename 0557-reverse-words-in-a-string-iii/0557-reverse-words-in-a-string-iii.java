class Solution {
    public String reverseWords(String s) {
   
       char s1[]=s.toCharArray();
       int n=s1.length;
       int i=0;
       for(int j=0;j<=n;j++){
        if(j==n||s1[j]==' '){
            reverse(s1,i,j-1);
            i=j+1;
        }
       }
    return new String(s1);
    }
    private void reverse(char[] s1,int l,int r){
    while(l<r){
        char temp=s1[l];
        s1[l]=s1[r];
        s1[r]=temp;
        l++;
        r--;
    }
}
    
}