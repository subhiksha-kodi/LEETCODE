class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a,b) -> Integer.compare(a[1],b[1]));
        int res=1;
        int pre=0;

        for (int i=1;i<points.length;i++){
            if (points[i][0]>points[pre][1]){
                res++;
                pre=i;
            }
        }
        return res;
    }
}