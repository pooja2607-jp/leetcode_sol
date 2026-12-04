class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> n1=new HashSet<>();
         Set<Integer> n2=new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            n1.add(nums1[i]);
        }
            for(int j=0;j<nums2.length;j++){
                n2.add(nums2[j]);
            }
       Set<Integer> d1=new HashSet<>(n1);
       Set<Integer> d2=new HashSet<>(n2);
       d1.removeAll(n2);
       d2.removeAll(n1);
       return Arrays.asList(new ArrayList<>(d1),new ArrayList<>(d2));
    }
}