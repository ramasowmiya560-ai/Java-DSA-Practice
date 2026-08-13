// package Overlap;


import java.util.Arrays;

public class Overlap
{

    public static void main(String[] args)
    {
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        int[][] merged = merge(intervals);
        for(int[] interval: merged)
        {
            System.out.print("[" + interval[0] + "," + interval[1] + "] ");
        }

    }

    private static int[][] merge(int[][] intervals)
    {

        int[][] merged = new int[intervals.length][2];

        int index = 0;

        for(int i=0; i<intervals.length;i++)
        {
            if(index ==0 || merged[index-1][1] < intervals[i][0])
            {
                merged[index++] = intervals[i];

            }
            else
            {
                merged[index-1][1] = Math.max(merged[index-1][1],intervals[i][1]);
            }

            }
        
        
        return Arrays.copyOf(merged,index);
    }
        
}

