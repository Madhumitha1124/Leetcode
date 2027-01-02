class Solution {
    public int secondHighest(String s) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
     StringBuilder dig=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                dig.append(s.charAt(i));
            }
        } 
        for(int i=0;i<dig.length();i++){
            int d=dig.charAt(i)-'0';
            if(d>max1){
                max2=max1;
                max1=d;

            }
            else if(d>max2 && d<max1){
                max2=d;
            }
        } 
      return max2 == Integer.MIN_VALUE ? -1 : max2;

    }
}