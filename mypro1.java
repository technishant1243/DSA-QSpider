
import java.util.Scanner;

public class mypro1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER FIRST NUMBER: ");
        int A = sc.nextInt();
        System.out.println("ENTER SECOND NUMBER: ");
        int B = sc.nextInt();

        if(A<B){
            System.out.println("B IS BIGER THAN A");
        }else{
            System.out.println("A IS LESS THAN B");
        }

    }
}
