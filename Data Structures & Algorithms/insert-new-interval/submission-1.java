class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> ans = new ArrayList<>();
        int n = intervals.length;
        int i = 0;
        while(i<n&&intervals[i][1] < newInterval[0]){
            ans.add(intervals[i]);
            i++;
        }

        while(i<n&&intervals[i][0]<=newInterval[1]){
            newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
            newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
            i++;
        }
        
        ans.add(new int[]{newInterval[0], newInterval[1]});

        while(i<n&&newInterval[1] < intervals[i][0]){
            ans.add(intervals[i]);
            i++;
        }

        return ans.toArray(new int[0][]);
    }
}
