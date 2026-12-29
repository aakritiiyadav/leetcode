class Solution {
    public boolean canPartition(int[] nums) {
       int n =nums.length;
       int sum=0;
       for(int num:nums){
        sum+=num;
       }
       if(sum%2!=0)return false;
       int target=sum/2;
       Boolean[][] dp = new Boolean[n][target + 1];
       return solve(nums,n-1,target,dp);
    }
    Boolean solve(int[]nums,int i,int target,Boolean[][]dp){
        if(target==0)return true;
        if(i==0)return(nums[0]==target);
        if(dp[i][target]!=null)return dp[i][target];
        
            Boolean notTake= solve(nums, i-1,target,dp);
            Boolean take=false;
            if(nums[i]<=target){
                take=solve(nums,i-1,target-nums[i],dp);
            }
            return dp[i][target] = take || notTake;
        
    }
}