import java.util.Scanner;

class odd{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER YOUR NUMBER:");
        int a=sc.nextInt();
        if(a%2==1)
        System.out.println("ODD");
        else
            System.out.println("EVEN");
         sc.close();
    }
   
}