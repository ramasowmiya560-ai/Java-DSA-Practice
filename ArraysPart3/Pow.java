public class Pow
 {

    private static  double power(double x, long n)
    {
        if(n==0 ) return 1;
        if(n==1) return x;

        if(n%2 == 0 )
        
            return power(x*x, n/2);
        
        else

            return x * power(x, n-1);


    }

    private static
    double myPow(double x, long n)
    {
        if(n<0)
            return 1/power(x,-n);

            return power(x,n);
    }

    public static void main(String[] args)
    {
        double x = 2.0;
        int n = 10;

        double result = myPow(x,n);

        System.out.println(x + "^" + n + " = " + result);
        
    }
    
}
