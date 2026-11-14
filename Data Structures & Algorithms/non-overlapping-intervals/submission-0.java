class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[] current = intervals[0];
        int ans = 0;
        int n = intervals.length;
        for(int i = 1;i<n;i++){
            if(intervals[i][0]<current[1]){
                current[1] = Math.min(intervals[i][1], current[1]);
                ans++;
            }else{
                current = intervals[i];
            }
        }
        return ans;
    }
}
