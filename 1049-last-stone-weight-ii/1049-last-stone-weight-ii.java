class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int sum=0;
        for(int num:stones){
            sum+=num;

        }
        int target=sum/2;
        boolean dp[][]= new boolean[n+1][target+1];
        for(int i=0;i<=n;i++){
            dp[i][0]=true;
        }
        
        for(int i =1;i<=n;i++){
            for(int j=1;j<=target;j++){
              boolean notTake=dp[i-1][j];
              boolean take=false;
              if(stones[i-1]<=j){
                take=dp[i-1][j-stones[i-1]];

              }
              dp[i][j]=take||notTake;

            }
        }
        int mini=Integer.MAX_VALUE;
        for(int i =0;i<=target;i++){
            if(dp[n][i]){
                int s2=sum-i;
                mini=Math.min(mini,Math.abs(i-s2));
            }


        }
        return mini;
    }
}