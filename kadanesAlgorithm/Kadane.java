package kadanesAlgorithm;

public class Kadane
{
    public static int kadane(int arr[])
    {

        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        System.out.println(maxSum);
        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i];
            // maxSum = Math.max(maxSum, sum);

            if(sum>maxSum)
            {
                maxSum = sum;
            }
            if(sum<0)
            {
                sum=0;
            }

        }
        
            
            
        
        return maxSum;
    }



    public static void main(String[] args) {
        int arr[] = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(kadane(arr));
    }
    
}
