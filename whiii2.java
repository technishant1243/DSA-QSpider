import java.util.Scanner;
public class whiii2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        while(n>0){
        int digit=n%10;
        if(digit % 2 ==  1){
            System.out.println(digit);

            n=n/10;
        }
        sc.close();
        }
    }
    
}
