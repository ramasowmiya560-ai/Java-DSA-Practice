import java.util.Arrays;

public class MissingRepeat
{

    private static int[] method(int[] arr)
    {
        int n= arr.length;
        int repeating = -1;
        int missed = -1;

        int sum=0;
        int sumOfSquares=0;

        int total = (n*(n+1))/2;
        int totalSquares = (n*(n+1)*(2*n+1))/6;

        for(int i=0;i<n;i++)
        {
            sum+=arr[i];
            sumOfSquares+=arr[i]*arr[i];
        }


        


        int val1 = sum-total ;          //y-x
        int val2 = sumOfSquares - totalSquares;         //y2-x2
        val2 = val2/val1;          //y+x




        int x  = (val1+val2)/2;
        int y = x - val1;
        repeating = x;
        missed = y;
        return new int[]{repeating, missed};
    }
    public static void main(String[] args)
    {
        int[] arr = {1, 2, 3, 4, 4, 6};         //{4,5}

        System.out.println(Arrays.toString(method(arr)));
            System.out.println();
            int[] result = method(arr);
            System.out.println("Repeating number: " + result[0]);
            System.out.println("Missing number: " + result[1]);

    }
}