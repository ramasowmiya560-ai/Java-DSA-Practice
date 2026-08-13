public class ReversePairsCount
{
// use merge sort with array list for optimization
// here comes th ebrute force approach
    private static int merge(int[] nums, int low  )

    {
        int count=0;

        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i] > 2*nums[j])
                {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args)
    {
        int[] nums = {1,3,2,3,1};

        int ans = merge(nums,0);

        System.out.println("The number of reverse pairs are: " + ans);
    }
    
}
