import java.util.Arrays;
import java.util.Scanner;
class arrayreverse {
    public static void main(String[] args){
        int[] arr=new int[5];
        Scanner sc=new Scanner(System.in);
         System.out.println("enter elements");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
       int i=0;
       int j=arr.length-1;
       while(i<j){
           int temp=arr[i];
           arr[i]=arr[j];
           arr[j]=temp;
           i++;
           j--;
       }
        System.out.println(Arrays.toString(arr));
        sc.close();
        }
    }