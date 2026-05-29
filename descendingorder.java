import java.util.*;
class Descendingorder{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("ENTER THE SIZE OF ARRAY :");
        int x=sc.nextInt();
        int[] arr=new int[x];
       for(int i=0;i<arr.length;i++){
        System.out.print("ENTER THE ELEMENT "+(i+1)+" : ");
        arr[i]=sc.nextInt();
       }
       System.out.println(Arrays.toString(arr));
       Arrays.sort(arr);
         System.out.println("=======DESCENDING ORDER=======");
       for(int i=arr.length-1;i>=0;i--){
             System.out.print(arr[i]+" ");
       }
         sc.close();
    }
}