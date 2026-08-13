import java.util.List;
import java.util.ArrayList;
import java.util.Collections;


class Main
{
    public static List<List<Integer>> generate(int numbers)
    {
        List<List<Integer>> result = new ArrayList<>();

        for(int i=0;i<numbers;i++)
        {
            List<Integer> row = new ArrayList<>(Collections.nCopies(i+1,1));

            

            for(int j=1;j<i;j++)

            {
                row.set(j, result.get(i-1).get(j-1) + result.get(i-1).get(j) );

            }
            result.add(row);

        }

        return result;
    }


    public static void main(String[] args)
    {
        int numbers = 5;
        List<List<Integer>> result = generate(numbers);

        for (List<Integer> row : result) {
            for (Integer val : row) System.out.print(val + " ");
            System.out.println();
        }
    }
}