
import java.util.Arrays;
import java.util.Scanner;
class LinearSearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER THE SIZE OF ARRAY:");
        int x=sc.nextInt();
        
        int[] arr=new int[x];
        for(int i=0;i<arr.length;i++){
            System.out.print("enter the element "+(i+1)+" :");
            arr[i]=sc.nextInt();
        }
        
        
        System.out.println(Arrays.toString(arr));
        System.out.print("enter the search element :");
        int a=sc.nextInt();
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==a){
                System.out.print("element found at "+(i+1));
                found=true;
                break;
            }
    
    }
    if(found==false){
                System.out.print("element not found");
            }
                sc.close();
    }

}
        
