class Solution {
    public int searchInsert(int[] nums, int target) {
        int n=nums.length;
        int left=0;
        int right=n-1;
        int res=0;

        while (left<=right){
            int mid=(left+right)/2;
            if (nums[mid]==target){
                return mid;
            }
            else if (nums[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }

        if (nums[n-1]<target) return n;
        if (nums[0]>target) return 0;
        for (int i=1;i<n;i++){
            if (nums[i-1]<target && nums[i]>target){
                res=i;
            }
        }
        return res;
    }
}