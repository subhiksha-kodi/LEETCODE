class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();

        for (int num:nums){
            set.add(num);
        }

        int count=0;
        int max=0;
        for (int num:set){
            int temp=num;
            count=0;
            if (!set.contains(temp-1)){
                count++;
                max=Math.max(max,count);
                while (set.contains(temp+1)){
                    count++;
                    temp++;
                    max=Math.max(count,max);
                }
            }
        }
        return max;
    }
}