class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer>[] bucket=new List[nums.length+1];
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int n : nums) map.put(n,map.getOrDefault(n,0)+1);

        for(int key : map.keySet()){
            int feq=map.get(key);
            if(bucket[feq] == null){
                bucket[feq]=new ArrayList<>();
            }
            bucket[feq].add(key);
        }
        int count=0;
        List<Integer> ans=new ArrayList<>();
        for(int i=bucket.length-1;i>=0 && count<k;i--){
            if(bucket[i]!=null){
               for(Integer value : bucket[i]){
                ans.add(value);
                count++;
               }
            }
        }
       int[] answer=new int[ans.size()];
       for(int i=0;i<answer.length;i++){
        answer[i]=ans.get(i);
       } 
       return answer;
    }
}