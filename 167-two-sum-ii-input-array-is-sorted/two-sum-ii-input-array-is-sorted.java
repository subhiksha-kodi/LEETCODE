class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length;
        Map<Integer,Integer> map=new HashMap<>();

        for (int i=1;i<=n;i++){
            int key=target-numbers[i-1];
            if (map.containsKey(key)){
                int[] res=new int[]{i,map.get(key)+1};
                Arrays.sort(res);
                return res;
            }
            map.put(numbers[i-1],i-1);
        }
        return new int[]{};
    }
}