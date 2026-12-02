class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int m=triangle.size();
        int[][]dp=new int[m][m];
        int ans=Integer.MAX_VALUE;
        for(int[] rows:dp){
            Arrays.fill(rows,Integer.MAX_VALUE);
        }
        for(int j=0;j<triangle.get(m-1).size();j++){
            ans=Math.min(ans,solve(m-1,j,triangle,dp));
        }
        return ans;
    }
    private int solve(int i,int j,List<List<Integer>> triangle,int[][]dp){
        if(i==0&&j==0){
            return triangle.get(0).get(0);
        }
        if(j<0||j>=triangle.get(i).size()){
            return Integer.MAX_VALUE;
        }
        if(dp[i][j]!=Integer.MAX_VALUE){
            return dp[i][j];
        }
        int up=solve(i-1,j,triangle,dp);
        int right=solve(i-1,j-1,triangle,dp);
        dp[i][j]=triangle.get(i).get(j)+Math.min(up,right);
        return dp[i][j];
    }
}