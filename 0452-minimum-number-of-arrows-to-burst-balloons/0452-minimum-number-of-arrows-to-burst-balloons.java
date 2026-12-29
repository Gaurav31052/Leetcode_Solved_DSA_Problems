class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a, b) -> Integer.compare(a[0], b[0]));
        int prevstart = points[0][0];
        int prevend = points[0][1];
        int count =1;

        for(int i=1;i<points.length;i++){
            if(points[i][0]>prevend){
                count++;
                prevstart = points[i][0];
                prevend = points[i][1];
            }
            else{
                prevstart = Math.max(prevstart, points[i][0]);
                prevend = Math.min(prevend, points[i][1]);
            }
        }
        return count;
    }
}