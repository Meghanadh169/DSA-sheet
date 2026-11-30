class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int[][] dp=new int[n][amount+1];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        int min=findmincoins(n-1,amount,coins,dp);
        return (min==1000000009) ? -1 : min;
       

    }
    private int findmincoins(int index,int amount,int[] coins,int[][] dp){
        
        if(index==0){
            if((amount%coins[index]==0)) return amount/coins[index];
            else return 1000000009;
            
        }
        if(dp[index][amount]!=-1) return dp[index][amount];

        int notpick=0+ findmincoins(index-1,amount,coins,dp);
        int pick =Integer.MAX_VALUE;
        if(coins[index]<=amount){
            pick=1+ findmincoins(index,amount-coins[index],coins,dp);
        }
        return dp[index][amount]= Math.min(pick,notpick);
    }
}