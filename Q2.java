
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        // int a = 10;
        System.out.println("Enter first number: " );
        int b = sc.nextInt();
        System.out.println("Enter Second number: ");
        // int b = 0;

        if(a<b){
            System.out.println("B is Bigger than A");
        }else{
            System.out.println("A is smaller  than B");
        }

        

    }
}
