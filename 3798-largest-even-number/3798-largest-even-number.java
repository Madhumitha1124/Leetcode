class Solution {
    public String largestEven(String s) {
        StringBuilder ans=new StringBuilder();

        for(int i=s.length()-1;i>=0;i--){
             int a=s.charAt(i)-'0';
             if(a==2){
                 return s.substring(0,i+1);
             }
        }
        return "";
        
    }
}