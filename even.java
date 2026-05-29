
import java.util.*;
class even{
    public static boolean even(int a){
       return a%2==0;
    }
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       System.out.print("ENTER THE NUMBER :");
       int a =sc.nextInt();
        boolean result=even(a);
       if(result){
           System.out.println("even number");
       }
       else {
           System.out.print("odd number");
       }
       sc.close();
    }
}
