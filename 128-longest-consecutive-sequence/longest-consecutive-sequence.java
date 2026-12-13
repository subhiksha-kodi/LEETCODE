class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        HashSet<Integer> set=new HashSet<>();

        for (int num:nums){
            set.add(num);
        }

        int count=0;
        int max=0;
        for (int num:set){
            if (!set.contains(num-1)){
                count=1;
                int digit=num;
                while (set.contains(digit+1)){
                    digit++;
                    count++;
                }
                max=Math.max(max,count);
            }
        }
        return max;
    }
}