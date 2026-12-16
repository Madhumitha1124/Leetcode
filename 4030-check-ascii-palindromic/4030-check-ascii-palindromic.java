class Solution {
    public boolean isPalindromic(String s) {
     //  StringBuilder ans=new StringBuilder()
        String add="";
        for(char c:s.toCharArray()){
            String binary=String.format("%8s",Integer.toBinaryString(c)).replace(' ','0');
            add+=binary;
            
        }
       // System.out.println(add);
         String ans="";
        for(int i=add.length()-1;i>=0;i--){
               ans+=add.charAt(i);
    
        }
      //  System.out.println(ans);
        if(!add.equals(ans)){
           return false;
        }
        else{
            
             return true;
        }
        

        //return true;
        
    }
}