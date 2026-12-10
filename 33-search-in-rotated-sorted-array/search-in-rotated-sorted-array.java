class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length;
        int index=-1;
        
        int left=0;
        int right=n-1;

        while (left<right){
            int mid=(left+right)/2;

            if (nums[mid]>nums[right]){
                left=mid+1;
            }
            else{
                right=mid;
            }
        }

        index=(left-1+n)%n;

        left=0;
        right=index;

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

        left=index+1;
        right=n-1;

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
        return -1;
    }
}