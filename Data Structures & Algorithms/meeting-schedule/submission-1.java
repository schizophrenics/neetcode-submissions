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
        /*
            0 30 5 10

            after sorting accoring to the start times
            check previous element's end compare it with the start of the new element
            like
            start1 > end0

        */

        intervals.sort((a,b) -> Integer.compare(a.start, b.start));

        if(intervals.size() < 1){
            return true;
        }

        for(int i = 1; i < intervals.size(); i++){
            if(intervals.get(i).start < intervals.get(i-1).end){
                return false;
                
            }
        }
        return true;


    }
}
