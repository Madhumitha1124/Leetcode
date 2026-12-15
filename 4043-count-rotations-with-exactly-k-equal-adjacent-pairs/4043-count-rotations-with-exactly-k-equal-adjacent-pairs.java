class Solution {
    public int countRotations(String s, int k) {
        int count=0;
        int ans=0;
        String rotate="";
       for(int i=0;i<s.length();i++){
            rotate=s.substring(i)+s.substring(0,i);
       count=0;
        for(int j=0;j<rotate.length()-1;j++){
            if(rotate.charAt(j)==rotate.charAt(j+1)){
                count++;
            }
        }
        if(count==k){
            ans++;
        }
       }
        
        return ans;
        
    }
}