import java.util.Arrays;
import java.util.Scanner;
class elementssearchinarray{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        //ARRAY CREATION
        System.out.print("ENTER THE SIZE OF ARRAY:");
        int x=sc.nextInt();
        int[] arr=new int[x];
        for(int j=0;j<arr.length;j++){
            System.out.print("ENTER THE ARRAY ELEMENTS :");
            arr[j]=sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        System.out.print("ENTER THE SEARCH ELEMENT:");
        int a=sc.nextInt();//Search element
        boolean found=false;
        
        //searching the elements
        for(int i=0;i<arr.length;i++){
            if(a==arr[i]){
                System.out.println("element found at :"+i);
                found=true;
                break;
            }
        }
        if(found==false){
            System.out.println("element not found");
        }
        sc.close();
    }
}