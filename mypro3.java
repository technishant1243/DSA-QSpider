
import java.util.Scanner;

public class mypro3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a charcter : ");
        char ch = sc.nextLine().charAt(0);

        if(ch>='A' && ch<='Z' || ch>='a' && ch<='z' ){
            System.out.println("YES IT IS AN ALPHABET ");
        }else{
            System.out.println("NO ITS NOT ");
        }

        }
    
    }

