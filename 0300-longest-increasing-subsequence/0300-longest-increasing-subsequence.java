class Solution {
    public int lengthOfLIS(int[] nums) {
        ArrayList<Integer> list=new ArrayList<>();
        int n=nums.length;
        if(n==1) return 1;
        list.add(nums[0]);
        for(int i=1;i<n;i++){

            if(nums[i]>list.get(list.size()-1)){
                list.add(nums[i]);
            }
            else{
                int index=findplaceindex(0,list.size()-1,nums[i],list);
                list.set(index,nums[i]);
            }
        }
        return list.size();

    }
    private static int findplaceindex(int l,int r,int target,ArrayList<Integer> list){

        

        while(l<r){

            int mid=l + (r - l)/2;
            if(list.get(mid)<target){
                l=mid+1;
            }
            else{
                r=mid;
            }
        }
        return r;
    }
}