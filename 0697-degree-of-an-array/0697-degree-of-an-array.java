class Solution {
    public int findShortestSubArray(int[] nums) {
      HashMap<Integer,Integer> ans=new HashMap<>();
      int maxcount=0;
      for (int num : nums) {
            ans.put(num, ans.getOrDefault(num, 0) + 1);
            maxcount=Math.max(maxcount,ans.get(num));
        }
        int minlen=nums.length;
        for(Integer key:ans.keySet()){
            if(ans.get(key)==maxcount){
                int start=0;
                while(nums[start]!=key){
                    start++;
                }
                int end=nums.length-1;
                while(nums[end]!=key){
                    end--;
                }
                minlen=Math.min(minlen,end-start+1);
            }
        }
       

      return minlen;
      
    }
}