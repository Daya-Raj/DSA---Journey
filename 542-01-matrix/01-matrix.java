class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        int[][] moves = {{0,1},{0,-1},{1,0},{-1,0}};
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(mat[i][j]==0){
                    q.add(new int[]{i,j});
                }
                else{
                    mat[i][j]=Integer.MAX_VALUE;
                }
            }
        }
        while(!q.isEmpty()){
            int[] cell = q.poll();
            int dx = cell[0];
            int dy = cell[1];
            for(int[] move:moves){
                int newR = dx+move[0];
                int newC = dy+move[1];
                if(newR>=0 && newR<n && newC>=0 && newC<m && mat[newR][newC]>mat[dx][dy]){
                    mat[newR][newC]=mat[dx][dy]+1;
                    q.add(new int[]{newR,newC});
                }
            }
        }
        return mat;
    }
}