class Solution {
    int[][] dp;
    public List<Integer> getRow(int n) {
        List<Integer> ans = new ArrayList<>();
        dp = new int[n+1][n+1];
        for(int i = 0;i<=n;i++){
            dp[i][0] = 1;
            dp[i][i] = 1;
            for(int j = 1;j<i;j++){
                dp[i][j] = dp[i-1][j]+dp[i-1][j-1];
            }
        }
        for(int i = 0;i<=n;i++){
            ans.add(dp[n][i]);
        }
        return ans;
    }
}