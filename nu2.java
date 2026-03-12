public class nu2 {

    public static void main(String[] args) {
        int n=100;
        int i=1;
        int sum=0;

        while(i<=n ){
            if(i%2==0){
                sum=sum+i*i+2;
                
            }
            i++;
        }
          System.out.println("answer is: " i + sum);
    }
    
}