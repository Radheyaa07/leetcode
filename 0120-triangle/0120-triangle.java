class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int m=triangle.size();
        int[][]dp=new int[m][m];
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<m;i++){
            for(int j=0;j<triangle.get(i).size();j++){
                if(i==0&&j==0){
                    dp[0][0]=triangle.get(0).get(0);
                    continue;
                }
                int up=Integer.MAX_VALUE;
                int right=Integer.MAX_VALUE;
                 if(i>0&&j<triangle.get(i-1).size()) up=dp[i-1][j];
                  if(i>0&&j>0) right=dp[i-1][j-1];
                dp[i][j]=triangle.get(i).get(j)+Math.min(up,right);
            }
        }
        for(int j=0;j<triangle.get(m-1).size();j++){
            ans=Math.min(ans,dp[m-1][j]);
        }
        return ans;
    }
}