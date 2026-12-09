class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] dp=new int[nums.length+1][nums.length+1];
        // for(int[] row : dp){
        //     Arrays.fill(row,-1);
        // }
        // return findLIS(0,-1,nums,dp);


        // tabulation method 

        for(int i=0;i<=nums.length;i++){
            dp[nums.length][i]=0;
        }
        for(int index=nums.length-1;index>=0;index--){

            for(int prev_index=0;prev_index<=nums.length;prev_index++){
                 int len= 0 + dp[index+1][prev_index];

        if(prev_index==0|| nums[index]>nums[prev_index-1]){
             len = Math.max(len,1+ dp[index+1][index+1]);

        }
          dp[index][prev_index]=len;
            }
        }
       return  dp[0][0];
    }
    // private static int findLIS(int index,int prev_index,int[] nums,int[][] dp){
 

    //       if(index==nums.length) return 0;
    //       if(dp[index][prev_index+1] !=-1)return dp[index][prev_index+1];
    //     int len= 0 + findLIS(index+1,prev_index,nums,dp);

    //     if(prev_index==-1 || nums[index]>nums[prev_index]){
    //          len = Math.max(len,1+ findLIS(index+1,index,nums,dp));

    //     }
    //     return dp[index][prev_index+1]=len;
    // }
}