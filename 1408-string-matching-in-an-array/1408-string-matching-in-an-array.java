class Solution {
    public List<String> stringMatching(String[] words) {
        List<String> ans=new ArrayList<>();
        for(int i=0;i<words.length;i++){
            for(int j=0;j<words.length;j++){
                if(i!=j && words[j].contains(words[i])){
                    ans.add(words[i]);
                }
            }
        }
        
       HashSet<String> set=new HashSet<>();
       for(int i=0;i<ans.size();i++){
        set.add(ans.get(i));

       }
List<String> list = new ArrayList<>(set);
return list;
        
    }
}