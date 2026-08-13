// package ArraysPart2;

import java.util.*;
import java.io.*;

public class MergeSortedArrays
{
    public static int[] merge(int[] arr1, int[] arr2)
    {

        // merge two sorted arrays into one sorted array without any extra space
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] merged = new int[n1+n2];

        int i=0, j=0, k=0;

        while(i<n1 && j<n2)
        {
            if(arr1[i] < arr2[j])
            {
                merged[k++] = arr1[i++];
            }
            else
            {
                merged[k++] = arr2[j++];
            }
        }


        while(i<n1)
        {
            merged[k++] = arr1[i++];
        }



        while(j<n2)
        {
            merged[k++] = arr2[j++];
        }

        Set <Integer> set = new HashSet<>();
        for(int e: merged)
        {
            set.add(e);
        }
int index=0;
        for(int s : set)

        {
            merged[index++] = s;
        }
        return merged;


    }

    public static void main(String[] args)
    {
        int[] arr1 ={1,2,3,5,6};
        int[] arr2 ={2,4,5,7,8};
        int[] merged = merge(arr1,arr2);

        for(int e : merged)
        {
            System.out.print(e+" ");
        }
    }
    
}
