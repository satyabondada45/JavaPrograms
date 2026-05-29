import java.util.Scanner;

class comparing_numbers{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
    System.out.print("Enter First Number:");
    int i=sc.nextInt();
    
    System.out.print("Enter Second Number:");
    int j=sc.nextInt();
    
    if(i<j)
    System.out.println(i+" is less than "+j);
    else
    System.out.println(i+" is greater than "+j);
sc.close();
    }
    
    }
