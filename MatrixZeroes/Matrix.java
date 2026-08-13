package MatrixZeroes;
// Brute Force Approach

// input arr =[[0,1,1][1,2,3]];
// output arr =[[0,0,0][0,2,3]];

// as the 0,0 index is zero the elements in 0th row and 0th column should be replaced by 0


public class Matrix
{


    // creating a non-static method

    public void setZeroes(int[][] arr)
    {

        int m= arr.length;
        int n = arr[0].length;


        // traversing the whole array
        for(int i = 0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {



                if(arr[i][j]==0)
                {

                    // checking different rows with same columns for zeroes
                    for(int row=0;row < m;row++)
                    {
                        if(arr[row][j]!=0)
                        {
                            arr[row][j]=-1;
                        }
                    }

// checking different clos with same rows for zeroes
                    
                    for(int col=0;col < n;col++)
                    {
                        if(arr[i][col]!=0)
                        {
                            arr[i][col]=-1;
                        }
                    }


                }
            }
        }      // end of arr traversal


        // replacing -1 with 0

        for(int i=0;i<n;i++)
        {

        for(int j=0;j<n;j++)
            {
                if(arr[i][j]==-1)
                {
                    arr[i][j]=0;
                }
            }
        }


// Printing the arr elements using its index values

        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
            System.out.println(arr[i][j]);
            }
        }
    }



    // Main method
    public static void main(String [] args)
    {
        Matrix m = new Matrix();

        int[][] arr = {{0,2,3},{1,2,3},{1,2,3}};

        m.setZeroes(arr);
    }
}