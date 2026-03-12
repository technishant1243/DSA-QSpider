
import java.util.Scanner;

public class mypro2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int a = sc.nextInt();

        System.out.println("Enter the second number: ");
        int b = sc.nextInt();

        System.out.println("Enter the third number: ");
        int c = sc.nextInt();

        if(a==b && b==c){
            System.out.println("ALL ARE EQUAL");
        }
        else if(a>b && a>c){
            System.out.println("A IS BIGGER THAN B AND C : " + a );
        }
        else if(b>a && b>c){
            System.out.println("B IS BIGGER THAN A AND C " + b);
        }
        else if(c>a && c>b){
            System.out.println("C IS BIGGER THAN A AND C " + c);

        }else{
            
            System.out.println("Biggest number = " + c);
        }
        }
        }
        
    
