import java.util.Arrays;
import java.util.Scanner;
class AddArrayElements {
    public static void main(String[] args){
        int[] arr=new int[5];
        Scanner sc=new Scanner(System.in);
         System.out.println("enter elements");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        //SUM OF FIRST ELEMENT AND LAST ELEMENT
        int result=0;
        int i=0;
        int j=arr.length-1;
        result=arr[i]+arr[j];
        System.out.println("FIRST ELEMENT + LAST ELEMENT IN THE ARRAYS"+result);
        
        
        }
    }