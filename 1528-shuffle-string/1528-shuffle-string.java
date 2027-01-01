class Solution {
    public String restoreString(String s, int[] indices) {
        char[] res=new char[s.length()];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            res[indices[i]]=c;
        }
        return new String(res);

        }
        
    }
