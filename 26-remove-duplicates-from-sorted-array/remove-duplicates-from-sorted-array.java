class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;

        for (int i=0;i<n;i++){
            for (int j=i+1;j<n;j++){
                if (nums[i]==nums[j]){
                    int start=j;
                    while (start<n-1){
                        int temp=nums[start];
                        nums[start]=nums[start+1];
                        nums[start+1]=temp;
                        start++;
                    }
                    j--;
                    n--;
                }
            }
        }
        return n;
    }
}