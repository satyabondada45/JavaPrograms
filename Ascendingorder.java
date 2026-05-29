import java.util.*;
class Ascendingorder{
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
       System.out.println("=======SORTED ARRAY=========");
       System.out.println(Arrays.toString(arr));
       sc.close();
    }
}