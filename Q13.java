public class Q13 {
    public static void main(String args[]){
          int n =580367;
        Printeven(n);
    }
    
    public static void Printeven(int n){
         while(n>0){
            if(n%2==0){
                System.out.println(n);
                n=n/10;
            }
         }
        
    }
}
