class Solution {
    private  int count=0;
    public  void dfs(int[][]grid,int i,int j){
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length||grid[i][j]==0){
            count++;
            return;
        }
        if(grid[i][j]==-1){
            return;
        }
        grid[i][j]=-1;
        dfs(grid,i+1,j);
        dfs(grid,i-1,j);
        dfs(grid,i,j+1);
        dfs(grid,i,j-1);
    }
    public int islandPerimeter(int[][] grid) {
      count=0;
        int row=grid.length;
        int col=grid[0].length;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==1){

                    dfs(grid,i,j);
                     return count;
                }
            }
        }
        return count;
    }
}