import java.util.HashSet;
public class LongSequence
{
    private static int longestSequence(int[] arr)


    {

        int n =arr.length;
        int longest =1;


        HashSet<Integer> set = new HashSet<>();

        for(int i= 0 ;i<n ;i++)
        {
            set.add(arr[i]);

        }

        for(int it :set)
        {
            if(!set.contains(it-1))
            {
                int x=it;
                int count=1;

                while(set.contains(x+1))
                {
                    count+=1;
                    x+=1;
                }
                longest=Math.max(longest,count);
            }
            
        }
        return longest;

    }
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5,100,200,6};
        System.out.println(longestSequence(arr));
    }
}