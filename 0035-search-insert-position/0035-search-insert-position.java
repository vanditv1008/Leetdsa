class Solution {
    public int searchInsert(int[] nums, int target) {
        int lp=0;
        int rp=nums.length-1;
        int idx=nums.length;
        while(lp<=rp){
            int mid=lp+(rp-lp)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]<target){
                lp=mid+1;
                idx=lp;
            }else{
                rp=mid-1;
                idx=rp;
            }
        }
    return lp;
    }
}