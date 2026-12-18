class Solution {
    public boolean sharecommanword(String w1,String w2){
        boolean [] seen =new boolean[26];
        for(char c:w1.toCharArray()){
            seen[c-'a']=true;
        }
        for(char c:w2.toCharArray()){
          if(seen[c-'a']){
            return true;
          }
        }
        return false;
    }
    public int maxProduct(String[] words) {
        int max=0;
       // List<String> ans=new ArrayList<>();
        for(int i=0;i<words.length;i++){
            for(int j=i+1;j<words.length;j++){
                if(!sharecommanword(words[i],words[j])){
                    int pro= words[i].length() * words[j].length();
                    max=Math.max(pro,max);
                }
                
            }
        }
        return max ;
        
    }
}