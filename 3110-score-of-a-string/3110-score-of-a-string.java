class Solution {
    public int scoreOfString(String s) {
        char [] ch=s.toCharArray();
        int sum=0;
        for(int i=1;i<=s.length()-1;i++){
            int diff=Math.abs(ch[i]-ch[i-1]);
            sum+=diff;
            System.out.println(sum);
        }
        return sum;
        
    }
}