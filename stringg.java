public class stringg {

    public static boolean isPalindrom(String s) {
        s=s.toLowerCase();
        int start=0;
         int end=s.length()-1;

        while(start<end){
            if(s.charAt(start) != s.charAt(end)){
                return  false;

                }
                start++;
                end--;

        }
        return  true;

    }
    public static void main(String[] args) {
        String s="NISHANT";

        if(isPalindrom(s)){
             System.out.println(isPalindrom(s));

        }else{
            System.out.println(s + " is not palindrome");
        }
       
    }
    
}
