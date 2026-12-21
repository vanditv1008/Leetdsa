class Solution {
    public boolean search(int[] nums, int target) {
        int lp = 0;
        int rp = nums.length - 1;

        while (lp <= rp) {
            int mid = lp + (rp - lp) / 2;

            if (nums[mid] == target) {
                return true;
            }
            // Handle duplicates
            if (nums[lp] == nums[mid] && nums[mid] == nums[rp]) {
                lp++;
                rp--;
                continue;
            }
            // Left half is sorted toh left element chota hoga mid element se
            if (nums[lp] <= nums[mid]) {
                if (nums[lp] <= target && target < nums[mid]) {
                    rp = mid - 1;
                } else {
                    lp = mid + 1;
                }
            }
            // Right half is sorted toh right element bada hoga mid se
            else {
                if (nums[mid] < target && target <= nums[rp]) {
                    lp = mid + 1;
                } else {
                    rp = mid - 1;
                }
            }
        }
        return false;
    }
}