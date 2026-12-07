class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
           int count= map.getOrDefault(i,0)+1;
           if(count>n/2){
            return i;
           }
           map.put(i,count);
        }
        
        return -1;
    }
}