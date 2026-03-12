public class Bi {

    public static void main(String [] args){
         int  n = 6354657;
         int  biggestDigit = BiggestNUm(n);
         System.out.println(biggestDigit);
    }

    public static int BiggestNUm(int n){
        int biggest=n%10;
        while(n>0){
            int rem=n%10;
            if(rem>biggest){
                biggest = rem;
               
            }
         n=n/10;    
        }
        return biggest;
            
      
    }
}
