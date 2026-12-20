class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);

        for(int i=0; i<nums.length-3; i++){

            if(i>0 && nums[i]==nums[i-1]) continue;

            for(int j=i+1; j<nums.length-2; j++){

                if(j>i+1 && nums[j]==nums[j-1]) continue;

                int lp=j+1;
                int rp=nums.length-1;

                while(lp<rp){

                    long sum=(long)nums[i]+nums[j]+nums[lp]+nums[rp];

                    if(sum==target){
                        ans.add(Arrays.asList(nums[i],nums[j],
                                             nums[lp],nums[rp]));

                        lp++;
                        rp--;

                        while(lp<rp && nums[lp]==nums[lp-1]){
                            lp++;
                        }

                        while(lp<rp && nums[rp]==nums[rp+1]){
                            rp--;
                        }

                    }else if(sum<target){
                        lp++;
                    }else{
                        rp--;
                    }
                }
            }
        }
        return ans;
    }
}
        


        

        
    