class Solution {
    public int minimumAverageDifference(int[] nums) {
       int n=nums.length;
        long total=0;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
        }
        long leftsum=0;
        long mindiff=Long.MAX_VALUE;
        int result=0;
        for(int i=0;i<nums.length;i++){
            leftsum+=nums[i];
            long leftavg=leftsum/(i+1);

        long rightavg=0;
        if(i!=n-1){
            rightavg=(total-leftsum)/(n-i-1);
        }
        long diff=Math.abs(leftavg-rightavg);
        if(diff< mindiff){
            mindiff=diff;
            result=i;
        }

        }
        return result;
        
    }
}