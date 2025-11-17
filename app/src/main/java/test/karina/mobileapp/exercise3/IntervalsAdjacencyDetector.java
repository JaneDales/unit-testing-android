package test.karina.mobileapp.exercise3;

import test.karina.mobileapp.example3.Interval;

public class IntervalsAdjacencyDetector {

    /**
     * @return true if the intervals are adjacent, but don't overlap
     */
    public boolean isAdjacent(Interval interval1, Interval interval2) {
        return interval1.getEnd() == interval2.getStart()
                || interval2.getEnd() == interval1.getStart();
    }

}
