import java.util.*;

class StringComparison{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER THE NAME :");
        String name=sc.next();
        System.out.print("ENTER THE  SEARCHING NAME :");
        String n=sc.next();
        if(name.equalsIgnoreCase(n)){
            System.out.println("MATCH FOUND ");
        }
        else{
            System.out.println("match not found");
        }
        sc.close();
    }
}