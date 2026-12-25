class Solution {
    public String reversePrefix(String word, char ch) {
        StringBuilder ans=new StringBuilder();
         StringBuilder ans1=new StringBuilder();
         
        int index=0;
        for(int i=0;i<word.length();i++){
                char c=word.charAt(i);
                if(c==ch){
                      index=i;
                      break;
                }

        }
       for(int i=0;i<=index;i++){
             ans.append(word.charAt(i));
       }
       for(int i=index+1;i<word.length();i++){
            ans1.append(word.charAt(i));
       }
       ans.reverse();
       ans.append(ans1);
       if(index!=0){
               return ans.toString();
       }
       else{
        return word;
       }
        
    }
}