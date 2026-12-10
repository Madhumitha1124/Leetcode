class Solution {
    public String rearrangeString(String s, char x, char y) {
        StringBuilder first=new StringBuilder();
        StringBuilder middle=new StringBuilder();
        StringBuilder last=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch==y){
                first.append(ch);
            }
            else if(ch==x){
                last.append(ch);
            }
            else{
                middle.append(ch);
            }
        }
        return first.toString()+last.toString()+middle.toString();
    }
}