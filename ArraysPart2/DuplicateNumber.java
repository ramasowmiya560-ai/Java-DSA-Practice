// package ArraysPart2;

import java.util.*;

public class DuplicateNumber
{

    public static void main(String[] args)
    {
        int temp;
        int[] arr ={1,2,3,4,5,5,1};
        // sort the pair
        for(int i=0; i<arr.length;i++)
        {
            if(arr[i]<arr[i+1])
            {
                temp = arr[i];
                arr[i]=arr[i+1];
                
                arr[i]=temp;
            }
        }




        

        for(int i=0; i<arr.length-1;i++)
        {

            
            if(arr[i] == arr[i+1])
            {
                System.out.print(arr[i]);
                
            
            }

        }
    }
    
}
