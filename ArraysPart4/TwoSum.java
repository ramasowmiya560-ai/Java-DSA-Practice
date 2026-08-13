package ArraysPart4;

import java.util.Arrays;
import java.util.List;

public class TwoSum 
{
    private static List<Integer> twoSum(int [] arr, int target)
    {
        int left = 0;
        int right = arr.length-1;

        Arrays.sort(arr);

        while(left < right)
        {
            int sum = arr[left] + arr[right];

            if(sum == target)
            {
                return List.of(left,right);
            }
            else if(sum < target)
            {
                left++;
            }
            else
            {
                right--;
            }
        }

        
        return null;
    }

    public static void main(String[] args) 
    {
        int[] arr = {2,7,11,15};
        int target = 9;

        List<Integer> ans = twoSum(arr,target);

        System.out.print("The indices of the two numbers that add up to the target are: ");
        for(int it : ans)
        {
            System.out.print(it + " ");
        }
        System.out.println();
    }
    
}
