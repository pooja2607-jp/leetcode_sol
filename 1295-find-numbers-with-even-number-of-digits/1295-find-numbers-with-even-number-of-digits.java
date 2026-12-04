class Solution {
    public int even(int num){
        int count=0;
        while(num>0){
            num=num/10;
            count+=1;
        }
        return count;
    }
    public int findNumbers(int[] nums) {
        int c=0;
        for(int i=0;i<nums.length;i++){
            int x=even(nums[i]);
            if(x%2==0)
                c+=1;
        }
        return c;
    }
}