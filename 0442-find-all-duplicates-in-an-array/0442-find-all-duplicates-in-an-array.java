class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        Set<Integer> set=new HashSet<>();
        List<Integer> set1=new ArrayList<>();
       for(int x:nums){
        if(!set.add(x))
        set1.add(x);
       }
       return set1;
    }
}