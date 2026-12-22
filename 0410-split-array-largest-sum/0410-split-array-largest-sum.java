class Solution {
    public int splitArray(int[] nums, int k) {
        int low=0;
        int high=0;
        for(int num :nums){
            high+=num;
            low=Math.max(low,num);
        }
        while (low <= high) {
            int mid = low + (high - low) / 2;
        int count = countSubarrays(nums, mid);
            if (count > k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low;

    }
    public int countSubarrays(int nums[],int mid){
        int count=1;
        int sum=0;
        for(int num:nums){
            if(sum+num <=mid){
          
                sum+=num;
            }else{
                count++;
                sum=num;
            }
        }
        return count;
    }
}