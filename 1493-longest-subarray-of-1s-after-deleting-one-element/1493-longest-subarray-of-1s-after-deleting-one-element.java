class Solution {
    public int longestSubarray(int[] nums) {
        int left = 0;
        int zc = 0;
        int maxcnt = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                zc++;
                if (zc > 1) {
                    while (nums[left] != 0) {
                        left++;
                    }
                    left++;
                    zc--;
                }
            }
                maxcnt = Math.max(maxcnt, i - left);
            
        }
        
        return maxcnt;
    }
}