class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder ans=new StringBuilder();
        StringBuilder ans1=new StringBuilder();
        for(int i=0;i<k;i++){
               char c=s.charAt(i);
               ans.append(c);
        }
        for(int i=k;i<s.length();i++){
            char c=s.charAt(i);
            ans1.append(c);
        }

        ans.reverse();
        ans.append(ans1);
        return ans.toString();

        
    }
}