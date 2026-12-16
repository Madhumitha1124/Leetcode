class Solution {
    public boolean isPalindromic(String s) {
       StringBuilder ans=new StringBuilder();
       
        for(char c:s.toCharArray()){
            String binary=String.format("%8s",Integer.toBinaryString(c)).replace(' ','0');
            ans.append(binary);
            
        }
       String fo=ans.toString();
       String re=ans.reverse().toString();
       return fo.equals(re);
        
    }
}