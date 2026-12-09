class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] dp=new int[nums.length][nums.length+1];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        return findLIS(0,-1,nums,dp);
    }
    private static int findLIS(int index,int prev_index,int[] nums,int[][] dp){
 

          if(index==nums.length) return 0;
          if(dp[index][prev_index+1] !=-1)return dp[index][prev_index+1];
        int len= 0 + findLIS(index+1,prev_index,nums,dp);

        if(prev_index==-1 || nums[index]>nums[prev_index]){
             len = Math.max(len,1+ findLIS(index+1,index,nums,dp));

        }
        return dp[index][prev_index+1]=len;
    }
}