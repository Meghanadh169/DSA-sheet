class Solution {
    public int change(int amount, int[] coins) {
        int n=coins.length;
        
        int[][] dp=new int[n][amount+1];
         //Memoization method Implementation
        // for(int[] row: dp){
        //     Arrays.fill(row,-1);
        // }
        // int totalcount=findcombinationscount(n-1,amount,coins,dp);
        // return totalcount;
        // tabulation method
        //steps
        //  1. convert base case Implementation into dp initilization
        //  2. represent into for loops, one for loop or two for loops based on problem
        //  3.copy paste the recursive code from the memoization
        for(int s=0;s<=amount;s++){
             if(s %coins[0]==0){
                dp[0][s] = 1;
             }
        }
        for(int index=1;index<coins.length;index++){

            for(int sum=0;sum<=amount;sum++){
        int notpick=dp[index-1][sum];
        int pick=0;
        if(coins[index]<=sum){
            pick=dp[index][sum-coins[index]];
        }
         dp[index][sum]=notpick+ pick;
            }
        }
        return dp[n-1][amount];
    }
    //Memoization Method
    // private static int findcombinationscount(int index,int sum,int[] coins,int[][] dp){

        
    //     if(index==0) {
    //         if(sum %coins[0]==0) return 1;
    //         else return 0;
    //     }
    //     if(dp[index][sum] !=-1) return dp[index][sum];

    //     int notpick=findcombinationscount(index-1,sum,coins,dp);
    //     int pick=0;
    //     if(coins[index]<=sum){
    //         pick=findcombinationscount(index,sum-coins[index],coins,dp);
    //     }
    //     return dp[index][sum]=notpick+ pick;
    // }
}