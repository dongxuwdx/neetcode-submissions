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
    public int minMeetingRooms(List<Interval> intervals) {
        int n = intervals.size();
        if(n==0){
            return 0;
        }
        Collections.sort(intervals, (a, b) ->{
            if(a.start!=b.start){
                return a.start - b.start;
            }else{
                return a.end - b.end;
            }
        });
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(Interval interval : intervals){
            if(!minHeap.isEmpty()&&minHeap.peek() <= interval.start){
                minHeap.poll();
            }
            minHeap.add(interval.end);
        }
        return minHeap.size();
    }
}
