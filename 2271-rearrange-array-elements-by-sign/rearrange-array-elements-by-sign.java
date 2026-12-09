class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length,p=0,ng=0;
        int[] pos=new int[n/2];
        int[] neg=new int[n/2];

        for (int num:nums){
            if (num>=0) pos[p++]=num;
            else neg[ng++]=num;
        }

        p=0;
        ng=0;
        
        for (int i=0;i<n;i++){
            if (i%2==0){
                nums[i]=pos[p++];
            }
            else{
                nums[i]=neg[ng++];
            }
        }
        return nums;
    }
}