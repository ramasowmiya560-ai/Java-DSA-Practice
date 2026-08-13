// package ArraysPart3;

import java.util.Arrays;

public class Target2D
{


    // optimized approach using mathematical formula
    private static int[] method(int[][] arr, int target)
    {
        int n = arr.length;
        int m = arr[0].length;
        int low =0;
        int high = n*m-1;
        

    
        while(low<=high)
        {
    
             //finding mid index of 1D array
            int mid = (low + high)/2;



    // matrix to 1D array conversion formula
        int row = mid/m;
        int col = mid%m;

    
        if(arr[row][col]==target)
        
            return new int[] {row, col};
        
            else if(arr[row][col]<target)

            low = mid+1;
            else
            high = mid-1;


        }



        

        
        return new int[] {-1,-1};
    
    }


    public static void main(String[] args)
    {
        int[][] arr =
        {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}

        };
        int target = 7;
        
        System.out.println("Target found: "+ Arrays.toString(method(arr, target)));
    }
    
}
