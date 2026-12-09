class Solution {
    public int findMin(int[] nums) {
        int i=0;
        int j=nums.length-1;
        if(nums.length==1)
        {
            return nums[0];
        }
        int min=0;
        while(i<j){
            if(nums[i]>nums[j]){
            min=nums[j];
            i+=1;
            }
            else{
            min=nums[i];
            j-=1;
            }
        }
        return min;
    }
}