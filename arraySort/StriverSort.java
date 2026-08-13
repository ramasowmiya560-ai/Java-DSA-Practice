// package arraySort;

import java.util.*;

public class StriverSort 
{
    public static int[] sort(int [] arr)
    {
        // 0, 1, 2

        int low=0;
        int mid=0;
        int high=arr.length-1;

        for(int i=low;i<=high;i++)
        {
            if(arr[mid]==0)
        {
            swap(arr,low,mid);
            low++;
            mid++;

        }
        else if(arr[mid]==1)
        {
            mid++;
        }
        else
        {
            swap(arr,mid,high);
            high--;
        }
        }

        return arr;
        // return new int[]{low,mid,high};
        }
        
    

    private static void swap(int[] arr , int i , int j)
    {
        int temp = arr[i];
        arr[i] =arr[j];
        arr[j]=temp;

    }

    public static void main(String[] args)

    {
        int arr[] = {0,1,2,0,1,2};
        System.out.println(sort(arr));

        System.out.println(Arrays.toString(sort(arr)));
    }
    
}


