class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        Arrays.fill(dp,1);
        int[] hash=new int[n];
        int max=1;
        int lastindex=0;
        for(int i=0;i<n;i++){
             hash[i]=i;
            for(int prev=0;prev<i;prev++){

                if(nums[prev]<nums[i] && 1 + dp[prev]>dp[i]){
                    dp[i]=1+dp[prev];
                    hash[i]=prev;
            }
            }
            if(dp[i]>max){
              max=dp[i];
              lastindex=i;
            }

          
        }
        ArrayList<Integer> list=new ArrayList<>();
        int ind=0;
        list.add(nums[lastindex]);
        while(hash[lastindex]!=lastindex){
            lastindex=hash[lastindex];
           list.add(nums[lastindex]);
        }
        Collections.reverse(list);
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+ " ");
        }


        return max;
    
    }
}