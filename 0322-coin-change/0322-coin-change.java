class Solution {
    public int coinChange(int[] coins, int Amount) {
        int n=coins.length;
        int[][] dp=new int[n][Amount+1];
        //Memoization Implementation
        // for(int[] row : dp){
        //     Arrays.fill(row,-1);
        // }
        // int min=findmincoins(n-1,amount,coins,dp);
        // return (min==1000000009) ? -1 : min;
       //Tabulation method starting from here;

       for(int target=0;target<=Amount;target++){
        if((target% coins[0]==0)){
            dp[0][target]=(target/coins[0]);
        }
        else{
            dp[0][target]=1000000009;
        }
       }
       for(int index=1;index<coins.length;index++){

        for(int amount =0;amount<=Amount;amount++){
        int notpick=0+ dp[index-1][amount];
        int pick =Integer.MAX_VALUE;
        if(coins[index]<=amount){
            pick=1+ dp[index][amount-coins[index]];
        }
         dp[index][amount]= Math.min(pick,notpick);

        }
       }
       return (dp[n-1][Amount] == 1000000009 )? -1 : dp[n-1][Amount] ;

    }
    //Memoization method
    // private int findmincoins(int index,int amount,int[] coins,int[][] dp){
        
    //     if(index==0){
    //         if((amount%coins[index]==0)) return amount/coins[index];
    //         else return 1000000009;
            
    //     }
    //     if(dp[index][amount]!=-1) return dp[index][amount];

    //     int notpick=0+ findmincoins(index-1,amount,coins,dp);
    //     int pick =Integer.MAX_VALUE;
    //     if(coins[index]<=amount){
    //         pick=1+ findmincoins(index,amount-coins[index],coins,dp);
    //     }
    //     return dp[index][amount]= Math.min(pick,notpick);
    // }
}