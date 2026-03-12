public class Q16{
public static void main(String[] args) {
        SUM(n);
    }
    public static int SUM( int n){
         n = 2839;
        int sum=0;

        while(n>9){
            sum=0;
            while(n>0){
                sum=sum+n%10;
                n/=10;
            }
            n=sum;
        }
return  n;

    }
    
}