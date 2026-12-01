class Solution {
    public List<Integer> minAvailableDuration(int[][] slots1, int[][] slots2, int duration) {
        /*

            [[10,50],[65,68],[69, 70],[140,210]]
            [[0,11],[16,70]]


            algorithm

            while loop with the pointers

            which ever's end is smaller we should increment that pointer

        */
        Arrays.sort(slots1, (a,b) -> Integer.compare(a[0], b[0]));
        Arrays.sort(slots2, (a,b) -> Integer.compare(a[0], b[0]));

        ArrayList<Integer> emptyArray = new ArrayList<Integer>();

        int first = 0;
        int second = 0;
        while (first < slots1.length && second < slots2.length) {
            // condition
            

            List<Integer> interval = getInterval(slots1[first], slots2[second], duration);
            if (interval.size() != 0){
                return interval;
            }
            int end1 = slots1[first][1];
            int end2 = slots2[second][1];

            if (end1 < end2) {
                first++;
            } else {
                second++;
            }

        }
        return emptyArray;
    }

    private List<Integer> getInterval(int[] space1, int[] space2, int duration) {
        // conditon
        // return the new range

        // else
        // return an empty array

        int start = Math.max(space1[0], space2[0]);
        int end = Math.min(space1[1], space2[1]);

        List<Integer> interval = new ArrayList<Integer>();

        if((end - start) >= duration)
        {
            
            interval.add(start);
            interval.add(start+duration);
        }
            return interval;
    }
}
