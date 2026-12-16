class Solution {
    int[][] pac;
    int[][] atl;
    int[] dx = {-1,0,1,0};
    int[] dy = {0,1,0,-1};
    int r,c;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();
        r = heights.length;
        c = heights[0].length;
        pac = new int[r][c];
        atl = new int[r][c];
        for(int i = 0;i<r;i++){
            for(int j = 0;j<c;j++){
                if(i==0||j==0) dfs(i,j,pac,heights);
                if(i==r-1||j==c-1) dfs(i,j,atl,heights);
            }
        }
        for(int i = 0;i<r;i++){
            for(int j = 0;j<c;j++){
                if(pac[i][j]==1&&atl[i][j]==1){
                    res.add(Arrays.asList(i,j));
                }
            }
        }
        return res;
    }
    public void dfs(int i,int j,int[][] mat,int[][] grid){
        if(i<0||j<0||i>=r||j>=c||mat[i][j]==1) return;
        mat[i][j] = 1;
        for(int p = 0;p<dx.length;p++){
            int nx = i+dx[p];
            int ny = j+dy[p];
            if(nx>=0&&ny>=0&&nx<r&&ny<c&&grid[i][j]<=grid[nx][ny]&&mat[nx][ny]==0){
                dfs(nx,ny,mat,grid);
            }
        }
    }
}