import java.util.Scanner;

class ARRAYEXAMPLE{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //array creation
        System.out.print("ENTER NUMBER OF ELEMENTS:");
        int a=sc.nextInt();
        int[] arr=new int[a];
        
        //Inserting elements
        System.out.println("====ENTER "+a+" ELEMENTS:=====");
        for(int i=0;i<arr.length;i++){
            System.out.print("ENTER ELEMENT "+(i+1)+":");
            arr[i]=sc.nextInt();
        }
        //Showing array
        System.out.print("ARRAY ELEMENTS ARE:");
        for(int i=0;i<arr.length;i++){
            System.out.print("["+arr[i]+"]");
        }
        sc.close();
    }
}