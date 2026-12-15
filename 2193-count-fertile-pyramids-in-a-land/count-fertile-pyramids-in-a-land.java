class Solution {
    // Integer dp1 [][];
    // Integer dp2 [][];
    int count =0;
    private void forward(int [][] grid , int i , int r1 , int r2){
        if(i<0 || r1<0 || r2>= grid[0].length || i>= grid.length){ return;}
        boolean valid = true;
        for(int a = r1 ;a<=r2;a++){
            if(grid[i][a]!=1) valid = false;
        }
        if(valid){ 
            forward(grid,i+1,r1-1,r2+1);
            if( r2-r1 > 0)count++;}
    }
    private void backward(int [][] grid , int i , int r1 , int r2 ){
         if(i<0 || r1<0 || i>= grid.length || r2>= grid[0].length){ return;}

           boolean valid = true;
        for(int a = r1 ;a<=r2;a++){
            if(grid[i][a]!=1) {valid = false;
            break;}
        }
        if(valid){ 
            backward(grid,i-1,r1-1,r2+1);
            if( r2-r1 > 0)count++;}
    }
    public int countPyramids(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        // dp = new Integer [n][m];

        for(int i =0;i<n;i++){
            for(int j =0;j<m;j++){
                if(grid[i][j]!=0) {
                    forward(grid,i,j,j);
                    backward(grid,i,j,j);}
            }
        }
        
    return count;}
}