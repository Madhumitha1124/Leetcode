class Solution {
    public double trimMean(int[] arr) {
        Arrays.sort(arr);
        int k=arr.length/20;
        int [] trim=Arrays.copyOfRange(arr,k,arr.length-k);
        int sum=0;
        double avg=0;
        for(int i=0;i<trim.length;i++){
                sum+=trim[i];
                // avg=sum/trim.length;
        }
        return (double) sum/trim.length;
    }
}