class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            set1.add(nums1[i]);
        }
        Set<Integer> set2 = new HashSet<>();
        for(int i=0;i<nums2.length;i++){
            set2.add(nums2[i]);
        }
        int [] arr = new int[2];
        int cnt = 0;
        for(int i=0;i<nums1.length;i++){
            if(set2.contains(nums1[i])){
                cnt++;
            }
        }
        arr[0]=cnt;
        cnt = 0;
        for(int i=0;i<nums2.length;i++){
            if(set1.contains(nums2[i])){
                cnt++;
            }
        }
        arr[1]=cnt;
        return arr;
    }
}