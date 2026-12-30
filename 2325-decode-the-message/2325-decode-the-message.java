class Solution {
    public String decodeMessage(String key, String message) {
        char[]map=new char[126];
        map[' ']=' ';
         char next='a';
         for(int i=0;i<key.length() && next<='z';i++){
            char c=key.charAt(i);
            if(map[c]==0){
                map[c]=next++;
            }
         }
         char []out=new char[message.length()];
         for(int i=0;i<message.length();i++){
            out[i]=map[message.charAt(i)];
         }
         return new String(out);
        
    }
}