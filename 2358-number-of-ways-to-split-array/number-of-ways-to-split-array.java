class Solution {
    public int waysToSplitArray(int[] nums) {
        int n=nums.length;
        int count=0;
        long leftSum=0;
        long totSum=0;

        for (int num:nums){
            totSum+=num;
        }

        for (int i=0;i<n-1;i++){
            leftSum+=nums[i];
            long rightSum=totSum-leftSum;
            if (leftSum>=rightSum){
                count++;
            }
        }
        return count;
    }
}