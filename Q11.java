public class Q11 {
    public static void main(String[] args) {
        int n=5803767;

        while(n>0){
            int rem= n%10;
            System.out.println(rem);

            n=n/10;
        }
        
    }
}
