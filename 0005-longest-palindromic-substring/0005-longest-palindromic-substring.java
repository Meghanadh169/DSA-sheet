class Solution {
    public String longestPalindrome(String s) {
        

        int max=0;
         
        int start =0;
        int end=0;
        for(int i=0;i<s.length();i++){

            int odd=checkpalindrome(s,i,i);
            int even=checkpalindrome(s,i,i+1);
            max=Math.max(odd,even);
          if(max>end-start){
            start=i-(max-1)/2;
            end=i+(max/2);
          }

        }
        return s.substring(start,end+1);
    

    }
    private int checkpalindrome(String s, int l, int r){

        while(l>=0 && r<s.length() && s.charAt(l)==s.charAt(r)){
            l--;
            r++;
        }
        return r-l-1;
    }
}