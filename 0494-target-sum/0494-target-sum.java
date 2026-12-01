class Solution {
    public int findTargetSumWays(int[] nums, int target) {
       int n=nums.length;
        return countPartitions(n,target,nums);
    }

    public static int countPartitions(int n, int d, int[] arr) {
		// Write your code here.
	    int totalsum=0;
		for(int i=0;i<arr.length;i++) totalsum+=arr[i];

		if(totalsum-d < 0 || (totalsum-d) % 2 !=0) return 0;
		int count=findWays(arr,(totalsum-d)/2);
		return count;
	}
	 public static int findWays(int nums[], int tar) {
        // Write your code here.
 
        int n=nums.length;
        int[][] dp=new int[n][tar+1];
        for(int target=0;target<=tar;target++){
            if(target== 0 && nums[0]==0){
                  dp[0][target]= 2;
            }
            else if(target==0 || nums[0] == target){
                dp[0][target]=1;
            }
            else{
                dp[0][target] =0;
            }
        }
        for(int index=1 ;index<nums.length;index ++){

            for(int target=0;target <=tar;target ++){
              int notpick=dp[index-1][target];
              int pick=0;
              if(nums[index] <= target) {
                  pick =dp[index-1][target-nums[index]];
              }
              dp[index][target]=(notpick + pick);
            }
        }
        return dp[n-1][tar];

     }
    // private static int findtargetcount(int index,int sum,int[] nums,int target,int[][] dp,int totalsum){
    //     int count=0;
    //     if(index==0){
    //         if(sum+nums[0]== target) count++;
    //         if(sum-nums[0] == target) count++;
    //         return count;
    //     }
    //     int column=sum+totalsum;
    //     if(dp[index][column] !=-1) return dp[index][column];


    //     int positive=findtargetcount(index-1,sum+nums[index],nums,target,dp,totalsum);
    //     int negative=findtargetcount(index-1,sum-nums[index],nums,target,dp,totalsum);

    //     return dp[index][column]=negative + positive;
    // }
}