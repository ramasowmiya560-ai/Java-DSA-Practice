// package Overlap;

import java.util.Arrays;

public class MergeOverlap
{

    public static int[][] merge(int[][] intervals)

    {
        if(intervals.length <= 1)
        {
            return intervals;
        }

        // Sort the intervals based on the start time
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        // Create a new list to store the merged intervals
        int[][] merged = new int[intervals.length][2];
        int index = 0;



        // Iterate through the intervals and merge overlapping intervals
        for(int i=0; i<intervals.length;i++)
        {
            // If the current interval does not overlap with the previous interval, add it to the merged list
            if(index == 0 || merged[index-1][1] < intervals[i][0])
            {
                merged[index++] = intervals[i];
            }
            else
            {
                // If the current interval overlaps with the previous interval, merge them by updating the end time
                merged[index-1][1] = Math.max(merged[index-1][1], intervals[i][1]);
            }
        }


        // Return the merged intervals
        return Arrays.copyOf(merged, index);
        






    }



    public static void main(String[] args)
    {
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        int[][] merged = merge(intervals);
        for(int[] interval: merged)
        {
            System.out.print("[" + interval[0] + "," + interval[1] + "] ");
        }

    }
    
}
