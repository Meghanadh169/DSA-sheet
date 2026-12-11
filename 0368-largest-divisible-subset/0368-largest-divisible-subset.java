class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        List<Integer> list=new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;
           int[] dp=new int[n];
           Arrays.fill(dp,1);
           int[] hash=new int[n];
           int max=0;
           int lastindex=0;
        for(int i=0;i<n;i++){
            
            hash[i]=i;

            for(int prev=0;prev<i;prev++){

                if(nums[i] % nums[prev] == 0 && 1 + dp[prev]> dp[i]){
                    dp[i]=dp[prev] + 1 ;
                    hash[i]=prev;
                }
            }
            if(dp[i]>max){
                max=dp[i];
                lastindex=i;
            }

        }

        int ind=0;
        list.add(nums[lastindex]);
        while(hash[lastindex]!=lastindex){
            lastindex=hash[lastindex];
            list.add(nums[lastindex]);

        }
        return list;
        
    }
}