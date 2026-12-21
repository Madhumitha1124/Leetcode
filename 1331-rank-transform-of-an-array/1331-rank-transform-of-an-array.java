class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] score=arr.clone();
        Arrays.sort(score);
        int [] ans=new int[arr.length];
        HashMap<Integer,Integer> rank=new HashMap<>();
        int ranks=1;
        for(int num:score){
            if(!rank.containsKey(num)){
                rank.put(num,ranks);
                ranks++;
            }
        }
        for(int i=0;i<arr.length;i++){
            ans[i]=rank.get(arr[i]);
        }
return ans;
        
        
    }
}