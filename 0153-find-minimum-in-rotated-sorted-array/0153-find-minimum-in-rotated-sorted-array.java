class Solution {
    public int findMin(int[] nums) {
        int bp=nums[0];
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]>nums[i+1]){
                bp=nums[i+1];
            }
        }
        return bp;
    }
}