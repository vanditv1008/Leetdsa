class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] ans=new int[nums.length];
        int[] even=new int[nums.length/2];      
        int[] odd=new int[nums.length/2];
        int j=0;
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                even[j]=nums[i];
                j++;
            }else{
                odd[k]=nums[i];
                k++;
            }
        }
        j=0;
        k=0;
        int i=0;
        while(j<even.length){
            nums[i]=even[j];
            j++;
            i=i+2;
        }
        i=1;
        while(k<odd.length){
            nums[i]=odd[k];
            k++;
            i=i+2;
        }
        return nums;
    }
}