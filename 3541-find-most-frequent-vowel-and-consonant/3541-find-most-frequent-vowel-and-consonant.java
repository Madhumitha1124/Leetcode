class Solution {
    public static boolean isVowel(char c){
        return c=='a'|| c=='e'|| c=='i'|| c=='o'||c=='u';
    }
    public int maxFreqSum(String s) {
        HashMap<Character,Integer>vcount=new HashMap<>();
        HashMap<Character,Integer>ccount=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(isVowel(c)){
                 vcount.put(c, vcount.getOrDefault(c, 0)+1);
            }
            else{
                 ccount.put(c, ccount.getOrDefault(c, 0)+1);
            }
            
        }
       int sum=0;
       int maxvow=0;
       int maxcon=0;
       for(int count : vcount.values()) {
            maxvow = Math.max(maxvow, count);
        }
        for(int count : ccount.values()) {
            maxcon = Math.max(maxcon, count);
        }
        sum=maxvow+maxcon;
       return sum;
       
        

        
    }
}