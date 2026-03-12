public class q1 {
    public static void main(String[] args) {
        int a =12;
        int b =23;
        int c =9;
        if(a==b && a==c ){
            System.out.println("All true same value is: " + a);
        }else if(a>b && a>c){
            System.out.println("Biggest value is: " + a);
        }else if(b>c){
            System.out.println("Biggest value is " + b);

        }else{
            System.out.println("Biggest value is : " + c);
        }
    }
    
}
