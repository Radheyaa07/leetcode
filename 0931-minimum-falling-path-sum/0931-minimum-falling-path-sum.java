class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[][]dp=new int[m][n];
        for(int[] row:dp){
            Arrays.fill(row,Integer.MAX_VALUE);
        }
        int ans=Integer.MAX_VALUE;
        for(int j=0;j<n;j++){
            ans=Math.min(ans,solve(m-1,j,matrix,dp));
        }
       return ans;
    }
    private int solve(int i,int j,int[][]matrix,int[][]dp){
        if(j<0||j>=matrix[0].length){
            return Integer.MAX_VALUE;
        }
        if(i==0){
                return matrix[0][j];
        }
        if(dp[i][j]!=Integer.MAX_VALUE){
            return dp[i][j];
        }
        int left=solve(i-1,j-1,matrix,dp);
        int right=solve(i-1,j+1,matrix,dp);
        int up=solve(i-1,j,matrix,dp);
        dp[i][j]=matrix[i][j]+Math.min(up,Math.min(left,right));
        return dp[i][j];
    }
}