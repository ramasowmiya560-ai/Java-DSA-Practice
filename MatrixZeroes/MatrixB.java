package MatrixZeroes;
public class MatrixB
{

    public void setZeroes(int [][] arr)
    {

        
        int m = arr.length;
        int n = arr[0].length;              


        // 1D array to store rows and  columns

        boolean[] row = new boolean[m];
        boolean[] col = new boolean[n];

        // arr traversal and storing index values of row and column which are 0
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(arr[i][j]==0)
                {
                    row[i]=true;
                    col[j]=true;
                }
            }
        }


        
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(row[i] || col[j])
                {
                    arr[i][j]=0;
                }
            }
        }

        
    }
    public static void main(String[] args)
    {
        Matrix m = new Matrix();

        int[][] arr = {{0,2,3},{1,3,3},{1,2,3}};

        m.setZeroes(arr);
    }
}
