public class numm{
    public static void main(String args[]){
        int num = 14;
        int count = 0;
        while(num>0){
            count++;
            if(num%2== 0){
                num = num/2;
            }
            else{
                num = num - 1;
            }
        }
        System.out.print("the count is "+count);
    }
}