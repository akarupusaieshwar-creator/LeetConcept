class Solution {
    static int[][] dp;
    public int minPathSum(int[][] arr) {
        int n = arr.length,m = arr[0].length;
        dp = new int[n][m];
        for(int[] a : dp) Arrays.fill(a,-1);
        return fun(arr,n-1,m-1);
    }
    public static int fun(int[][] arr,int n,int m){
        if(n == 0 && m == 0) return arr[n][m];
        if(n < 0 || m < 0) return Integer.MAX_VALUE;
        if(dp[n][m] != -1) return dp[n][m];
        return dp[n][m] = Math.min(fun(arr,n,m-1),fun(arr,n-1,m)) + arr[n][m];
    }
}