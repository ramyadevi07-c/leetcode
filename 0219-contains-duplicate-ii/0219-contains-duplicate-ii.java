import java.util.*;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i]) && Math.abs(map.get(nums[i]) - i )<=k){
                return true;
            }
            map.put(nums[i],i);
        }
        return false;
    }
}
/*
HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int currentnum = nums[i];
            if (map.containsKey(currentnum)) {
                int oldval = map.get(currentnum);
                if (i - oldval <= k) {
                    return true;
                }
            }

            map.put(currentnum, i);

        }
        return false;
*/
