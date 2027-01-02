class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        List<Integer>[] freq=new List[nums.length+1];
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int i=0;i<freq.length;i++){
            freq[i]=new ArrayList<>();
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            freq[entry.getValue()].add(entry.getKey());
        }
        int index=0;
        int[] ans=new int[k];
        for(int i=nums.length;i>0;i--){
            for(int num:freq[i]){
                ans[index++]=num;
                if(index==k)
                   return ans;
            }
        }
        return ans;

    }
}
