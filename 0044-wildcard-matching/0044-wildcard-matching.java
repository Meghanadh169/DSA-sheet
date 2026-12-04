class Solution {
   
public boolean isMatch(String s, String p) {
    int m = s.length();
    int n = p.length();

    boolean[][] dp = new boolean[m+1][n+1];

    dp[0][0] = true;

    // First column
    for(int i = 1; i <= m; i++) {
        dp[i][0] = false;
    }

    // First row
    for(int j = 1; j <= n; j++) {
        if(p.charAt(j-1) == '*') {
            dp[0][j] = dp[0][j-1];
        }
        else {
            dp[0][j] = false;
        }
    }

    // DP transitions
    for(int index1 = 1; index1 <= m; index1++) {
        for(int index2 = 1; index2 <= n; index2++) {

            if(s.charAt(index1-1) == p.charAt(index2-1) ||
               p.charAt(index2-1) == '?') {

                dp[index1][index2] = dp[index1-1][index2-1];
            }
            else if(p.charAt(index2-1) == '*') {

                dp[index1][index2] =
                    dp[index1][index2-1] ||
                    dp[index1-1][index2];
            }
            else {
                dp[index1][index2] = false;
            }
        }
    }

    return dp[m][n];
}

    private static Boolean wildcardmatching(int index1,int index2,String s,String p,Boolean[][] dp){

        if(index1==0 && index2==0) return true;
        if(index1>0 && index2==0) return false;
        if(index1==0 && index2 >0){
            for(int i=0;i<index2;i++){
                if(p.charAt(i)!='*')return false;
            }
            return true;
        }
        if(dp[index1][index2]!=null) return dp[index1][index2];



        if(s.charAt(index1-1)==p.charAt(index2-1) || p.charAt(index2-1)== '?'){
            dp[index1][index2]= wildcardmatching(index1-1,index2-1,s,p,dp);
        }
        else if(p.charAt(index2-1)=='*'){
            dp[index1][index2] =wildcardmatching(index1,index2-1,s,p,dp) || wildcardmatching(index1-1,index2,s,p,dp);
        }
        else{
            return dp[index1][index2] =false;
        }
        return dp[index1][index2];
    }
}