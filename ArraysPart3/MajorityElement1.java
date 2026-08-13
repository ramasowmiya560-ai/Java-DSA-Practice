public class MajorityElement1
{

    // ele occurences = more than n/2 times in an array  return that ele

    private static int majorElement(int[] nums)
    {

        int element = 0;;
        int count = 0;

        // find the potential majoirity element using Boyer-Moore Voting Algorithm

        for(int i=0;i<nums.length;i++)
        {
            if(count == 0)
            {
                element = nums[i];
                count = 1;

                
            }
            else if(element == nums[i])
            {
                count++;

            }
            else
            {
                count--;

            }

        }


        // verify the candidate is occured more than n/2 times

        int count1 =0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i] == element)
            {
                count1++;
            }
        }

        if(count1    > nums.length/2)
        {
            return element;
        }

        return -1; // return -1 if no majority element found



    }


    public static void main(String[] args)
    {
        int[] nums = {2, 2, 1, 1, 1, 2, 2};

        int result = majorElement(nums);

        System.out.println("Majority Element is : " + result);
    }
    
}
