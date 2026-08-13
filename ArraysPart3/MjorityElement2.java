import java.util.List;

public class MjorityElement2 
{
    private static List<Integer> majorityElement(int[] nums)
    {
        int ele = 0;
        int count =0;

        for(int i=0;i<nums.length;i++)
        {
            if(count ==0)
            {
                ele = nums[i];
                count=1;

        }
        else if(ele == nums[i])
        {
            count++;

        }
        else
        {
            count--;
        }
        }


        // count occurences
        int count1 =0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i] == ele)
            {
                count1++;
            }
        }

        // if count1 > n/3 then return the element
        if(count1 >= nums.length/3+1)
        {
            return List.of(ele);
        }

        return null;
    }

    public static void main(String[] args) {
        int[] arr = {11, 33, 33, 11, 33, 11};

        
        List<Integer> ans = majorityElement(arr);

        System.out.print("The majority elements are: ");
        for (int it : ans) {
            System.out.print(it + " ");
        }
        System.out.println();
    }
    
}
