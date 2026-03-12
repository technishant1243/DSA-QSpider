public class Q12 {
public static void main(String[] args) {
    int n=580367;
        printdigit(n);
    }
         
    public static void printdigit(int n) {
        while(n>0){
            int rem=n%10;
            System.out.println(rem);
            n=n/10;
        }
    
        
    }

}
