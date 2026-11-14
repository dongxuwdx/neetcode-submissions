/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        int n = intervals.size();
        if(n==0){
            return true;
        }
        Collections.sort(intervals, (a, b) -> {
            if(a.start != b.start){
                return a.start - b.start;
            }else{
                return a.end - b.end;
            }
        });
        
        int[] current = new int[] {intervals.get(0).start, intervals.get(0).end};
        for(int i = 1;i<n;i++){
            if(current[1]>intervals.get(i).start){
                return false;
            }else{
                current = new int[] {intervals.get(i).start, intervals.get(i).end};
            }
        }
        return true;
    }
}
