class Solution {
    public int maxCoins(int[] nums) {
         int[] temp=new int[nums.length+2];
        int[][] dp=new int[nums.length+2][nums.length+2];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
         temp[nums.length+1]=1;
         temp[0]=1;
         for(int i=0;i<nums.length;i++){
            temp[i+1]=nums[i];
         }
         return findmaxburst(1,nums.length,temp,dp);
    }
    private static int findmaxburst(int l,int r,int[] temp,int[][] dp){

        if(l>r) return 0;
        if(dp[l][r]!=-1) return dp[l][r];
         int max=Integer.MIN_VALUE;
        for(int i=l;i<=r;i++){

            int coins=temp[l-1] * temp[i] * temp[r+1] + findmaxburst(l,i-1,temp,dp) + findmaxburst(i+1,r,temp,dp);
            max=Math.max(max,coins);
        }
        return dp[l][r]=max;
    }
}