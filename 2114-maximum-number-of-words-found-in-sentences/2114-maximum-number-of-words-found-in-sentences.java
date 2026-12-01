class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxword=0;
        for(String sentence:sentences){
            int s=0;
            for(int i=0;i<sentence.length();i++){
                if(sentence.charAt(i)==' '){
                    s++;
                }
            }
            int wordCount=s+1;
            if(wordCount> maxword){
                maxword=wordCount;
            }
        }
        return maxword;
    }
}