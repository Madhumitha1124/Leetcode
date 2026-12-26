class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        int []count=new int[256];
        for(int num:bulbs){
            count[num]++;
        }
        for(int n:bulbs){
        if(count[n]%2!=0){
             ans.add(n);
             count[n]=0;
        }
        }
        Collections.sort(ans);
        return ans;
    }
}