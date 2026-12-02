class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();

        map.put(0,1);
        int prefixsum=0;
        int count=0;
        for(int val:nums){
           prefixsum+=val;
         
           int check=prefixsum-k;
           if(map.containsKey(check)){
            count+=map.get(check);
           }

             map.put(prefixsum,map.getOrDefault(prefixsum,0)+1);
        }
        return count;
    }
}