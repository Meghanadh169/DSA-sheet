class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m1=text1.length();
        int n1=text2.length();
        int[][] dp=new int[m1+1][n1+1];
        // for(int[] row : dp){
        //     Arrays.fill(row,-1);
        // }
        // int lcs=findlongestCommonSubSets(m,n,text1,text2,dp);
        // return lcs;
        // tabulation method;

        for(int i=1;i<=n1;i++)  dp[0][i]=0;
        for(int j=1;j<=m1;j++) dp[j][0]=0;

        for(int m=1;m<=m1;m++){

            for(int n=1;n<=n1;n++){

     int match=0;
     int notmatch1=0;
     int notmatch2=0;
     int finalnotmatch=0;
     if(text1.charAt(m-1)==text2.charAt(n-1)){
        match=1+ dp[m-1][n-1];
     }
     else{
        notmatch1=0 + dp[m][n-1];
        notmatch2= 0 + dp[m-1][n];
        finalnotmatch=Math.max(notmatch1,notmatch2);
     }
     dp[m][n] =Math.max(match,finalnotmatch);
            }
        }

        return dp[m1][n1];
    }
    //Memoization method
    // private static int findlongestCommonSubSets(int m,int n,String text1,String text2,int[][] dp){

    //        if(m==0 || n==0) return 0;
    //        if(dp[m][n]!=-1) return dp[m][n];
     
    //  int match=0;
    //  int notmatch1=0;
    //  int notmatch2=0;
    //  int finalnotmatch=0;
    //  if(text1.charAt(m-1)==text2.charAt(n-1)){
    //     match=1+ findlongestCommonSubSets(m-1,n-1,text1,text2,dp);
    //  }
    //  else{
    //     notmatch1=0 + findlongestCommonSubSets(m,n-1,text1,text2,dp);
    //     notmatch2= 0 + findlongestCommonSubSets(m-1,n,text1,text2,dp);
    //     finalnotmatch=Math.max(notmatch1,notmatch2);
    //  }
    //  return dp[m][n] =Math.max(match,finalnotmatch);

    // }
}