class Solution {
    public int removeElement(int[] nums, int val) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val) count++;
        }
        int index=0;
        for(int i=count;i<nums.length;i++){
            while(nums[index]!=val) index++;
            if(nums[i]!=val && index<count) {
                int k=nums[i];
                nums[i]=nums[index];
                nums[index]=k;
            }


        }
        return count;
    }
}