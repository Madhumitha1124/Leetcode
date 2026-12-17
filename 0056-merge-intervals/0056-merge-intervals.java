class Solution {

    public int[][] merge(int[][] intervals) {
        int n=intervals.length;
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));
        List<List<Integer>> list =new ArrayList<>();
        int[]curr=intervals[0];
        for(int i=0;i<intervals.length;i++){
            if(intervals[i][0]<=curr[1]){
                curr[1]=Math.max(curr[1],intervals[i][1]);
            }
            else{
               list.add(Arrays.asList(curr[0],curr[1]));
               curr=intervals[i];
            }
        }
        list.add(Arrays.asList(curr[0],curr[1]));
        int[][] array = list.stream()
    .map(innerList -> innerList.stream().mapToInt(Integer::intValue).toArray())
    .toArray(int[][]::new);
        return array;
    }
}