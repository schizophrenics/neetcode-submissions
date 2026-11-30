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
        
        intervals.sort((a,b) -> Integer.compare(a.start, b.start));

        HashMap<Integer, Interval> rooms = new HashMap<>();

        int roomSize = 0;
        int size = intervals.size();
        if(size < 1){
            return 0;
        }
        if(size >= 1){
            rooms.put(0, intervals.get(0));
            roomSize++;
        }

        for(int i = 1; i < size; i++){
            int roomNumber = 0;
            int flag = 0;
            while(roomNumber < roomSize){
                if(compareInterval(rooms.get(roomNumber), intervals.get(i))){
                    rooms.put(roomNumber, intervals.get(i));
                    flag = 1;
                    break;
                }
                roomNumber++;
            }
            if(flag == 0){
                rooms.put(roomSize, intervals.get(i));
                roomSize++;
            }
        }
        return roomSize;
    }

    private boolean compareInterval(Interval range1, Interval range2){
        if(range1.end > range2.start){
            return false;
        }
        return true;
    }
}
