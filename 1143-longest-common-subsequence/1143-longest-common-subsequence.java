class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m=text1.length();
        int n=text2.length();
        int[][] dp=new int[m+1][n+1];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        int lcs=findlongestCommonSubSets(m,n,text1,text2,dp);
        return lcs;
    }
    private static int findlongestCommonSubSets(int m,int n,String text1,String text2,int[][] dp){

           if(m==0 || n==0) return 0;
           if(dp[m][n]!=-1) return dp[m][n];
     
     int match=0;
     int notmatch1=0;
     int notmatch2=0;
     int finalnotmatch=0;
     if(text1.charAt(m-1)==text2.charAt(n-1)){
        match=1+ findlongestCommonSubSets(m-1,n-1,text1,text2,dp);
     }
     else{
        notmatch1=0 + findlongestCommonSubSets(m,n-1,text1,text2,dp);
        notmatch2= 0 + findlongestCommonSubSets(m-1,n,text1,text2,dp);
        finalnotmatch=Math.max(notmatch1,notmatch2);
     }
     return dp[m][n] =Math.max(match,finalnotmatch);

    }
}