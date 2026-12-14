class Solution {
    public int lengthOfLIS(int[] nums) {
        int [] len = new int[nums.length];
        int max = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            len[i]=1;
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    len[i]=Math.max(len[i],len[j]+1);
                }
            }
            if(len[i]>max){
                max = len[i];
            }
        }
        return max;
    }
}