class Solution {
    public List<String> summaryRanges(int[] nums) {
        int n=nums.length;

        List<String> res=new ArrayList<>();

        for (int i=0;i<n;i++){
            int start=nums[i];

            while (i+1<n && nums[i+1]==nums[i]+1){
                i++;
            }

            if (start==nums[i]){
                res.add(""+start);
            }
            else{
                res.add(start+"->"+nums[i]);
            }
        }
        return res;
    }
}