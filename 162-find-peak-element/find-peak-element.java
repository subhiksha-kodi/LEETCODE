class Solution {
    public int findPeakElement(int[] nums) {
        int n=nums.length;
        int[] temp=new int[n];

        for (int i=0;i<n;i++){
            temp[i]=nums[i];
        }

        Arrays.sort(temp);

        for (int i=0;i<n;i++){
            if (nums[i]==temp[n-1]){
                return i;
            }
        }
        return -1;
    }
}