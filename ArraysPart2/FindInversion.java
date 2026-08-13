import java.util.Scanner;

public class FindInversion
 {
    private static int  method(int[] arr)
    {
        int n= arr.length;
        int count=0;

        for(int i=0;i<n-1;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]>arr[j])
                {
                    count++;
                }
            }
        }

        return count;

    }

// for a descending order array, the number of inversions = n*n-1/2
    public static void main(String[] args)
    {
    

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements of the array: ");
        while (sc.hasNextInt()) {
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            break;
        }

        int inversionCount = method(arr);
        System.out.println("Number of inversions: " + inversionCount);

    }
    
}
