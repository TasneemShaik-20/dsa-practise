import java.util.*;
public class functions {
    // public static boolean isEven(int n ){
    //     if(n%2==0){
    //         return true;
    //     }
    //     return false;
    
       
    // }
    // public static void main(String[] args) {
    //   Scanner sc = new Scanner(System.in);
    //   int a = sc.nextInt();
    //   if(isEven(a)){
    //     System.out.println("given number "+a + " is even");
    //   }else{
    //     System.out.println("given number "+a + " is odd");
        
    //   }
    public static boolean isPalindrome(int n){
        int palvalue=n;
        int rev=0;
        int pow=0;
        while (n>0) {
            int rem=n%10;
            rev=rev*10+rem;
            pow++;
            n=n/10;
            
        }
            System.out.print(rev + " ");

        if(rev==palvalue){
            return true;
        }else{
            return false;
        }

    }
    public static void main(String[] args) {
        System.out.println(isPalindrome(567
        ));
    }









    }

