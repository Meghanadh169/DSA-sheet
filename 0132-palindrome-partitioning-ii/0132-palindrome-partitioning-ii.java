class Solution {
    public int minCut(String s) {
        int[] dp=new int[s.length()+1];
        
        for(int index=s.length()-1;index>=0;index--){
            
       
        int min=Integer.MAX_VALUE;
        for(int i=index;i<s.length();i++){
            
             if(ispalindrome(index,i,s)){
                int cost=1+ dp[i+1];
                min=Math.min(min,cost);
             }

        }
         dp[index]=min;
        }
        return dp[0] -1;
    }
    // private static int mincuts(int index,String s,int[] dp){

    //     if(index==s.length()) return 0;
    //     if(dp[index]!=-1) return dp[index];
    //     StringBuilder sb=new StringBuilder();
    //     int min=Integer.MAX_VALUE;
    //     for(int i=index;i<s.length();i++){
    //          sb.append(s.charAt(i));
    //          if(ispalindrome(0,sb.size()-1,sb)){
    //             int cost=1+ mincuts(i+1,s,dp);
    //             min=Math.min(min,cost);
    //          }

    //     }
    //     return dp[index]=min;
    // }
    //   private static boolean ispalindrome(StringBuilder sb){

    //     String temp = sb.toString();
    //     String rev = new StringBuilder(sb).reverse().toString();

    //     return temp.equals(rev);
    // }
    private static boolean ispalindrome(int l,int r, String s){

        while(l<r){
            if(s.charAt(l)!=s.charAt(r)) return false;
            else{
                l++;
                r--;
            }

            
        }
        return true;
    }
}