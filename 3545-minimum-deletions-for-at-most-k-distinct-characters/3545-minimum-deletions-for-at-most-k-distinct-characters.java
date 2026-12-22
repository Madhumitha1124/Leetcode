class Solution {
    public int minDeletion(String s, int k) {
        int []count=new int[26];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            count[c-'a']++;
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<26;i++){
            if(count[i]>0){
                ans.add(count[i]);
            }
        }
        Collections.sort(ans);
        int c=0;
        for(int i=0;i<ans.size()-k;i++){
            c+=ans.get(i);
        }
        return c;
        
        
    }
}